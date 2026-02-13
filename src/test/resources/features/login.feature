@smoke
Feature: Login functionality

  Background:
    Given User is on the login page

  @valid
  Scenario Outline: Valid login with multiple users
    When User enters username "<username>" and password "<password>"
    Then User should see the dashboard

    Examples:
      | username      | password     |
      | standard_user | secret_sauce |
      | problem_user  | secret_sauce |

  @invalid @regression
  Scenario: Invalid login using DataTable
    When User enters following credentials
      | username        | password      |
      | locked_out_user | wrong_pass    |
    Then User should see error message
