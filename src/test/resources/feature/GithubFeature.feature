Feature: create github repository in feature

  Background:
    Given Base URI is set for Github Repository with authorization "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"

  Scenario: create Repository by giving authorization
    When I send my post request using "/user/repos"
    Then status code should be 201
    And validate the response data of github

    When I send my get request
    Then status code should be 200
    And validate the response data of Get

    When I send my patch request using "/repos/sivananthamlokesh-web/{repoName}"
    Then status code should be 200
    And validate the patched response data of github

    When I send my delete request using "/repos/sivananthamlokesh-web/{repoName}"
    Then status code should be 204