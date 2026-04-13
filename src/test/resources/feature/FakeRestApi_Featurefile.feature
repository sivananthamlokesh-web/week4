Feature: User crud operations

  Scenario: Verify POST,GET_ALL,GET_BY_ID,PUT and DELETE User
    Given Set the BaseURI

    When I send POST request to "/Users" with user details
    Then POST status code should be 200
    And validate the created user response

    When I send GET ALL request to "/Users"
    Then GET status code should be 200
    And validate all users response

    When I send GET request to "/Users/{id}" with user details
    Then GET status code should be 200
    And validate the fetched user response

    When I send PUT request to "/Users/{id}" with user details
    Then PUT status code should be 200
    And validate the updated user response

    When I send DELETE request to "/Users/{id}" with user details
    Then DELETE status code should be 200