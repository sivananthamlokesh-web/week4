package stepDefinition;

import static io.restassured.RestAssured.*;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class FakeRestApiUser_CrudOperations {

	Response response;
	long id = 1;

	String expectedUserName;
	String expectedPassword;

	String updatedUserName;
	String updatedPassword;

	@Given("Set the BaseURI")
	public void set_URI() {
		RestAssured.baseURI = "https://fakerestapi.azurewebsites.net/api/v1";
	}

	@When("I send POST request to {string} with user details")
	public void send_post_request(String endpoint) {

		expectedUserName = "Lokesh";
		expectedPassword = "Virat#@18";

		String reqbody = "{\n" + "  \"id\": 0,\n" + "  \"userName\": \"" + expectedUserName + "\",\n"
				+ "  \"password\": \"" + expectedPassword + "\"\n" + "}";

		response = given().contentType(ContentType.JSON).body(reqbody).when().post(endpoint);

		System.out.println("Post_Response---->"+response.asString());
	}

	@When("I send GET ALL request to {string}")
	public void send_get_all_users(String endpoint) {

		response = given().when().get(endpoint);

		System.out.println("Get_All-Response:"+response.asString());
	}

	@When("I send GET request to {string} with user details")
	public void send_get_by_id(String endpoint) {

		response = given().pathParam("id", id).when().get(endpoint);

		System.out.println("Get_Response_By_id--->"+response.asString());
	}

	@When("I send PUT request to {string} with user details")
	public void send_put_request(String endpoint) {

		updatedUserName = "Dhoni";
		updatedPassword = "Mahi@07";

		String reqbody = "{\n" + "  \"id\": " + id + ",\n" + "  \"userName\": \"" + updatedUserName + "\",\n"
				+ "  \"password\": \"" + updatedPassword + "\"\n" + "}";

		response = given().contentType(ContentType.JSON).pathParam("id", id).body(reqbody).when().put(endpoint);

		System.out.println("Updated Response:"+response.asString());
	}

	@When("I send DELETE request to {string} with user details")
	public void send_delete_request(String endpoint) {

		response = given().pathParam("id", id).when().delete(endpoint);

		System.out.println("Deleted Response-->"+response.asString());
	}

	@Then("POST status code should be {int}")
	public void validate_post_status(int expected) {
		Assert.assertEquals(response.getStatusCode(), expected);
	}

	@Then("GET status code should be {int}")
	public void validate_get_status(int expected) {
		response.then().statusCode(expected);
	}

	@Then("PUT status code should be {int}")
	public void validate_put_status(int expected) {
		Assert.assertEquals(response.getStatusCode(), expected);
	}

	@Then("DELETE status code should be {int}")
	public void validate_delete_status(int expected) {
		Assert.assertEquals(response.getStatusCode(), expected);
	}

	@Then("validate the created user response")
	public void validate_created_user_response() {
		Assert.assertEquals(response.jsonPath().getInt("id"), 0);
		Assert.assertEquals(response.jsonPath().getString("userName"), expectedUserName);
		Assert.assertEquals(response.jsonPath().getString("password"), expectedPassword);
	}

	@Then("validate all users response")
	public void validate_all_users_response() {
		Assert.assertTrue(response.asString().contains("id"));
	}

	@Then("validate the fetched user response")
	public void validate_fetched_user_response() {
		Assert.assertEquals(response.jsonPath().getInt("id"), (int) id);
	}

	@Then("validate the updated user response")
	public void validate_updated_user_response() {
		Assert.assertEquals(response.jsonPath().getInt("id"), (int) id);
		Assert.assertEquals(response.jsonPath().getString("userName"), updatedUserName);
		Assert.assertEquals(response.jsonPath().getString("password"), updatedPassword);
	}
}