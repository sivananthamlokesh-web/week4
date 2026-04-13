package stepDefinition;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojo.CreateEmployeeModels;

public class EmployeeModel {

    Response response;

    String designation;
    String dob;
    String email;
    String empName;
    int experience;
    String mobileNo;
    String project;
    String role;
    String username;
    String empId;

    @Given("Base URI is set for Employee Models")
    public void setURI() {
        baseURI = "http://49.249.28.218:8091";
    }

    @When("I send POST request to {string} using {string} {string} {string} {string} {string} {string} {string} {string} {string}")
    public void send_req(String endpoint,
                         String designation,
                         String dob,
                         String email,
                         String empName,
                         String experience,
                         String mobileNo,
                         String project,
                         String role,
                         String username) {

        long timeStamp = System.currentTimeMillis();

        this.designation = designation;
        this.dob = dob;
        this.email = email.replace("@", timeStamp + "@");
        this.empName = empName + timeStamp;
        this.experience = Integer.parseInt(experience);
        this.mobileNo = mobileNo;
        this.project = project;
        this.role = role;
        this.username = username + timeStamp;

        CreateEmployeeModels employee = new CreateEmployeeModels();
        employee.setDesignation(this.designation);
        employee.setDob(this.dob);
        employee.setEmail(this.email);
        employee.setEmpName(this.empName);
        employee.setExperience(this.experience);
        employee.setMobileNo(this.mobileNo);
        employee.setProject(this.project);
        employee.setRole(this.role);
        employee.setUsername(this.username);

        response = given()
                .contentType(ContentType.JSON)
                .body(employee)
                .log().all()
        .when()
                .post(endpoint);

        response.then().log().all();

        empId = response.jsonPath().getString("employeeId");
        System.out.println("Created Employee ID: " + empId);
    }

    @When("I send GET ALL EMPLOYEE request to {string}")
    public void get_employees(String endpoint) {
        response = given()
                .contentType(ContentType.JSON)
                .log().all()
        .when()
                .get(endpoint);

        response.then().log().all();
    }

    @When("I send Employee PATCH request to {string} to update experience to {int}")
    public void send_employee_patch_request(String endpoint, int updatedExperience) {

        Map<String, Object> patchBody = new HashMap<>();
        patchBody.put("experience", updatedExperience);

        response = given()
                .contentType(ContentType.JSON)
                .pathParam("empId", empId)
                .body(patchBody)
                .log().all()
        .when()
                .patch(endpoint);

        response.then().log().all();

        this.experience = updatedExperience;
    }

    @When("I send Employee DELETE request to {string}")
    public void send_employee_delete_request(String endpoint) {

        response = given()
                .contentType(ContentType.JSON)
                .pathParam("empId", empId)
                .log().all()
        .when()
                .delete(endpoint);

        response.then().log().all();
    }

    @Then("employee POST response statuscode should be {int}")
    public void checkPostStatusCode(int statusCode) {
        Assert.assertEquals(response.getStatusCode(), statusCode);
    }

    @Then("validate created employee response")
    public void check_Response() {
        response.then()
                .assertThat()
                .body("msg", equalTo("Employee Added Successfully"))
                .body("employeeName", equalTo(empName))
                .body("dob", equalTo(dob))
                .body("mobile", equalTo(mobileNo))
                .body("email", equalTo(email))
                .body("username", equalTo(username))
                .body("employeeId", notNullValue());
    }

    @Then("employee GET response statuscode should be {int}")
    public void checkgetStatusCode(int statusCode) {
        Assert.assertEquals(response.getStatusCode(), statusCode);
    }

    @Then("validate employee exists in get all response")
    public void checkget_Response() {
        response.then()
                .assertThat()
                .body("content.empId", hasItem(empId))
                .body("content.empName", hasItem(empName))
                .body("content.mobileNo", hasItem(mobileNo))
                .body("content.email", hasItem(email))
                .body("content.dob", hasItem(dob))
                .body("content.username", hasItem(username))
                .body("content.designation", hasItem(designation))
                .body("content.project", hasItem(project));
    }

    @Then("employee response status should be {int}")
    public void checkCommonStatusCode(int statusCode) {
        Assert.assertEquals(response.getStatusCode(), statusCode);
    }
}