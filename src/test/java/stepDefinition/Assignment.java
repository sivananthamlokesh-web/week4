package stepDefinition;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import pojo.CreateProject;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Assignment {

    Response response;
    String uniqueProjectName;

    @Given("Base URI is set for ninzahrm")
    public void setBaseURI() {
        baseURI = "http://49.249.28.218:8091";
    }

    @When("I send POST request with {string} {string} {string} {string}")
    public void sendPostRequest(String projectName, String createdBy, String status, String teamSize) {

        uniqueProjectName = projectName + System.currentTimeMillis();
  CreateProject c=new  CreateProject(uniqueProjectName,createdBy,status,teamSize);
        

        response = given()
                .contentType(ContentType.JSON)
                .body(c)
        .when()
                .post("/addProject");

        System.out.println("Created Project: " + uniqueProjectName);
    }

    @Then("response status of ninzahrm should be {int}")
    public void validateStatusCode(int statusCode) {
        response.then().assertThat().statusCode(statusCode);
    }

    @Then("ninzahrm response should contain {string}")
    public void validateResponse(String projectName) {
        response.then().assertThat().body("projectName", equalTo(uniqueProjectName));
    }
}