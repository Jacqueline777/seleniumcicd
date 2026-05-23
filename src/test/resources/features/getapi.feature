Feature: User API Testing

  @api
  Scenario: Verify Send email is successful
    Given we have a valid payload
    When user sends POST request
    Then user should get status code 200