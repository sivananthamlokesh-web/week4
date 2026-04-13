package stepDefinition;

import static io.restassured.RestAssured.*;

import java.util.HashMap;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Github {

    Response response;
    RequestSpecification req;
    String name;
    String description;

    @Given("Base URI is set for Github Repository with authorization {string}")
    public void createRepo(String auth) {
        req = given()
                .baseUri("https://api.github.com")
                .header("Authorization", "Bearer " + auth)
                .contentType(ContentType.JSON);
    }

    @When("I send my post request using {string}")
    public void send_req(String endpoint) {

        HashMap<String, Object> map = new HashMap<String, Object>();
        map.put("name", "Arun18"+System.currentTimeMillis());
        map.put("description", "BadBoy"+System.currentTimeMillis());

        this.name = (String) map.get("name");
        this.description = (String) map.get("description");

        response = req
                .body(map)
        .when()
                .post(endpoint);

        response.then().log().all();
    }

    @When("I send my get request")
    public void getrepo() {
        response = req
        .when()
                .get("/repos/sivananthamlokesh-web/" + name);

        response.then().log().all();
    }

    @When("I send my patch request using {string}")
    public void patchRepo(String endpoint) {
        HashMap<String, Object> map = new HashMap<String, Object>();
        map.put("name", name);
        map.put("description", "Not good boy");

        this.description = (String) map.get("description");

        response = req
                .pathParam("repoName", name)
                .body(map)
        .when()
                .patch(endpoint);

        response.then().log().all();
    }

    @When("I send my delete request using {string}")
    public void deleteRepo(String endpoint) {
        response = req
                .pathParam("repoName", name)
        .when()
                .delete(endpoint);

        response.then().log().all();
    }

    @Then("status code should be {int}")
    public void checkcode(int statusCode) {
        Assert.assertEquals(response.getStatusCode(), statusCode);
    }

    @Then("validate the response data of github")
    public void validateResponse() {
        Assert.assertEquals(response.jsonPath().getString("name"), name);
    }

    @Then("validate the response data of Get")
    public void validateGetResponse() {
        Assert.assertEquals(response.jsonPath().getString("name"), name);
    }

    @Then("validate the patched response data of github")
    public void validatePatchResponse() {
        Assert.assertEquals(response.jsonPath().getString("name"), name);
        Assert.assertEquals(response.jsonPath().getString("description"), description);
    }
}