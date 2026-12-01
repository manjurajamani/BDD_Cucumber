Feature: SauceDemo Login

  Scenario: Valid Password Login
    Given I open the Sauce Demo Login page
    When I enter username "standard_user" and password "secret_sauce"
    And Click the Login Button
    Then I should see the product page

  Scenario: Wrong password
    Given I open the Sauce Demo Login page
    When I enter username "standard_user" and password "wrong_password"
    And Click the Login Button
    Then I should see an error

  Scenario: Locked out user
    Given I open the Sauce Demo Login page
    When I enter username "locked_out_user" and password "secret_sauce"
    And Click the Login Button
    Then I should see an error

  Scenario: Empty username
    Given I open the Sauce Demo Login page
    When I enter username "" and password "secret_sauce"
    And Click the Login Button
    Then I should see an error

  Scenario: Empty password
    Given I open the Sauce Demo Login page
    When I enter username "standard_user" and password ""
    And Click the Login Button
    Then I should see an error

