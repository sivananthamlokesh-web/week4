package stepDefinition;

import static io.restassured.RestAssured.*;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class NinjaHrm_Crud {

    Response response;
    String projectId;

    String expectedCreatedBy;
    String expectedProjectName;
    String expectedStatus;
    int expectedTeamSize;

    String updatedCreatedBy;
    String updatedProjectName;
    String updatedStatus;
    int updatedTeamSize;

    @Given("Base URI is set for project API")
    public void base_uri_is_set_for_project_api() {
        RestAssured.baseURI = "http://49.249.28.218:8091";
    }

    @When("I send POST request to {string} with project details")
    public void i_send_post_request_to_with_project_details(String endpoint) {
        expectedCreatedBy = "Lokesh_" + System.currentTimeMillis();
        expectedProjectName = "MyProject_" + System.currentTimeMillis();
        expectedStatus = "Created";
        expectedTeamSize = 0;

        String requestBody = "{\n" +
                "  \"createdBy\": \"" + expectedCreatedBy + "\",\n" +
                "  \"projectName\": \"" + expectedProjectName + "\",\n" +
                "  \"status\": \"" + expectedStatus + "\",\n" +
                "  \"teamSize\": " + expectedTeamSize + "\n" +
                "}";

        response = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post(endpoint);

        projectId = response.jsonPath().getString("projectId");
        System.out.println("POST Response: " + response.asString());
        System.out.println("Project ID: " + projectId);
    }

    @When("I send GET request for project to {string}")
    public void i_send_get_request_for_project_to(String endpoint) {
        response = given()
                .pathParam("projectId", projectId)
                .when()
                .get(endpoint);

        System.out.println("GET Response: " + response.asString());
    }

    @When("I send PUT request for project to {string} with updated project details")
    public void i_send_put_request_for_project_to_with_updated_project_details(String endpoint) {
        updatedCreatedBy = "Loki" + System.currentTimeMillis();
        updatedProjectName = "UpdatedProject         " + System.currentTimeMillis();
        updatedStatus = "On Going";
        updatedTeamSize = 0;

        String requestBody = "{\n" +
                "  \"createdBy\": \"" + updatedCreatedBy + "\",\n" +
                "  \"projectName\": \"" + updatedProjectName + "\",\n" +
                "  \"status\": \"" + updatedStatus + "\",\n" +
                "  \"teamSize\": " + updatedTeamSize + "\n" +
                "}";

        response = given()
                .pathParam("projectId", projectId)
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .put(endpoint);

        System.out.println("PUT Response: " + response.asString());
    }

    @When("I send DELETE request for project to {string}")
    public void i_send_delete_request_for_project_to(String endpoint) {
        response = given()
                .pathParam("projectId", projectId)
                .when()
                .delete(endpoint);

        System.out.println("DELETE Response: " + response.asString());
    }

    @Then("response status code should be {int}")
    public void response_status_code_should_be(Integer statusCode) {
        Assert.assertEquals(response.getStatusCode(), statusCode.intValue());
    }

    @Then("validate the created project response")
    public void validate_the_created_project_response() {
        Assert.assertEquals(response.jsonPath().getString("projectName"), expectedProjectName);
        Assert.assertEquals(response.jsonPath().getString("createdBy"), expectedCreatedBy);
        Assert.assertEquals(response.jsonPath().getString("status"), expectedStatus);
    }

    @Then("validate the fetched project response")
    public void validate_the_fetched_project_response() {
        Assert.assertEquals(response.jsonPath().getString("projectId"), projectId);
        Assert.assertEquals(response.jsonPath().getString("projectName"), expectedProjectName);
        Assert.assertEquals(response.jsonPath().getString("createdBy"), expectedCreatedBy);
        Assert.assertEquals(response.jsonPath().getString("status"), expectedStatus);
    }

    @Then("validate the updated project response")
    public void validate_the_updated_project_response() {
        Assert.assertEquals(response.jsonPath().getString("projectId"), projectId);
        Assert.assertEquals(response.jsonPath().getString("projectName"), updatedProjectName);
        Assert.assertEquals(response.jsonPath().getString("createdBy"), updatedCreatedBy);
        Assert.assertEquals(response.jsonPath().getString("status"), updatedStatus);
    }
}