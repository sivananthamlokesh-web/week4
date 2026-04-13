Feature: Project API

  Scenario: Verify POST, Users GET, Project GET, PUT and DELETE
    Given Base URI is set for project API

    When I send POST request to "/addProject" with project details
    Then response status code should be 201
    And validate the created project response

    When I send GET request to "/api/v1/Users"
    Then response status code should be 200

    When I send GET request for project to "/project/{projectId}"
    Then response status code should be 200
    And validate the fetched project response

    When I send PUT request for project to "/project/{projectId}" with updated project details
    Then response status code should be 200
    And validate the updated project response

    When I send DELETE request for project to "/project/{projectId}"
    Then response status code should be 204