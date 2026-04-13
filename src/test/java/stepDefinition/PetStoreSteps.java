package stepDefinition;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.containsString;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PetStoreSteps {

    Response response;
    long petId;

    @Given("Base URI is set")
    public void base_uri_is_set() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
    }

    @When("I send POST request to {string}")
    public void i_send_post_request_to(String endpoint) {

        String body = "{\n" +
                "  \"name\": \"Doggie\",\n" +
                "  \"photoUrls\": [\"string\"],\n" +
                "  \"status\": \"available\"\n" +
                "}";

        response = given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post(endpoint);

        petId = response.jsonPath().getLong("id");

        System.out.println("Fetched Pet ID: " + petId);
    }

    @When("I send GET request to {string}")
    public void i_send_get_request_to(String endpoint) {
        response = given()
                .when()
                .get(endpoint.replace("{id}", String.valueOf(petId)));
    }

    @When("I send PUT request to {string}")
    public void i_send_put_request_to(String endpoint) {

        String body = "{\n" +
                "  \"id\": " + petId + ",\n" +
                "  \"name\": \"UpdatedDoggie\",\n" +
                "  \"photoUrls\": [\"string\"],\n" +
                "  \"status\": \"sold\"\n" +
                "}";

        response = given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put(endpoint);
    }

    @When("I send DELETE request to {string}")
    public void i_send_delete_request_to(String endpoint) {
        response = given()
                .when()
                .delete(endpoint.replace("{id}", String.valueOf(petId)));
    }

    @Then("response statuscode should be {int}")
    public void response_statuscode_should_be(Integer statusCode) {
        Assert.assertEquals(response.getStatusCode(), statusCode.intValue());
    }

    @Then("response should contain {string}")
    public void response_should_contain(String expectedText) {
        response.then().body(containsString(expectedText));
    }
}