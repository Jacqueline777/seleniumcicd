Feature: Login
#  @Second @First
  Scenario: Verify I can successfully login with valid credentials
    Given I access to "https://learning.kiwamitech.com"
    And I click on Login link
    And I have "jkamadi" username
    And I have "Areka" as my password
    When I click login button
    Then I should successfully login
  @First
  Scenario: Verify I cannot successfully login with invalid credentials
    Given I access to "https://learning.kiwamitech.com"
    And I click on Login link
    And I have "jkamadi89" username
    And I have "Areka" as my password
    When I click login button
    Then I should not successfully login

  @Smoke
  Scenario Outline: Verify I can use a lot of testdata in my scenario
    Given I access to "https://learning.kiwamitech.com"
    And I click on Login link
    And I have "<username>" username
    And I have "<password>" as my password
    When I click login button
    Then I should successfully login
    Examples:
      | username | password |
      | Jacky    | Areka    |
      | Jacky    | Areka22  |
      | Jacky    | Areka33  |
      | Jacky3   | Areka    |
      | Jacky5   | Areka    |
      | Jacky6   | Areka    |
      | Jacky7   | Areka    |
      | Jacky8   | Areka    |

