Feature: Login functionality

Scenario Outline: Login test
  Given user is on login page
  When user enters "<username>" and "<password>"
  Then user should validate "<result>"

Examples:
  | username   | password              | result  |
  | tomsmith   | SuperSecretPassword!  | success |
  | wronguser  | wrongpass             | fail    |