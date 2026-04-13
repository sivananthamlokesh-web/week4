#Author Loki

Feature: CRUD operation on petstore

Scenario: Validating pet creation
  Given Base URI is set
  When I send POST request to "/pet"
  Then response statuscode should be 200

Scenario: Validating pet retrieval
  Given Base URI is set
  When I send POST request to "/pet"
  And I send GET request to "/pet/{id}"
  Then response statuscode should be 200

Scenario: Validating pet update
  Given Base URI is set
  When I send POST request to "/pet"
  And I send PUT request to "/pet"
  Then response statuscode should be 200

Scenario: Validating pet deletion
  Given Base URI is set
  When I send POST request to "/pet"
  And I send DELETE request to "/pet/{id}"
  Then response statuscode should be 200