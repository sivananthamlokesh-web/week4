# Author Lokesh
@multi
Feature: CRUD operations on multiple data table

  Background:
    Given Base URI is set for multiple data table

  Scenario: Creating project with data table multiple data
    When I send POST request with project details
      | createdBy | projectName | status    | teamSize |
      | Lokii     | API11       | Created   | 0        |
      | Lokii     | API12       | Completed | 0        |
      | Lokii     | API13       | Created   | 0        |
      | Lokii     | API14       | Completed | 0        |
    Then response status code should be 201 for data multi