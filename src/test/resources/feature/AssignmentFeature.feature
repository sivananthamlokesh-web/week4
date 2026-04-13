Feature: Create Multiple Projects in ninzahrm

  Background:
    Given Base URI is set for ninzahrm

  Scenario Outline: Create project with different data
    When I send POST request with "<projectName>" "<createdBy>" "<status>" "<teamSize>"
    Then response status of ninzahrm should be 201
    And ninzahrm response should contain "<projectName>"

    Examples: 
      | projectName   | createdBy | status    | teamSize |
      | Alpha_Project11 | Lokesh2   | Created   | 0        |
      | Beta_Project11  | Lokesh2   | Ongoing   | 0        |
      | Gamma_Project11 | Lokesh2   | Completed | 0        |
      | Delta_Project11 | Lokesh2   | Created   | 0        |
      | Epsilon_Proj11  | Lokesh2   | Ongoing   | 0        |