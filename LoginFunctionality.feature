Feature: Login Action for Scenario Outline
  Scenario Outline is used for Data Driven Testing inside Cucumber
  Scenario Outline: Successful Login with Valid Credentials
    Given User is on Home Page
    When User Navigate to LogIn Page
    And User enters "<username>" and "<password>"
    Then Message displayed Login Successfully
    Examples:
      | username | password |
      | standard_user | secret_sauce |
      | problem_user | secret_sauce |
