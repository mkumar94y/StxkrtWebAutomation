Feature: Login Functionality


@Test
Scenario: Verify Login with client ID
   Given  User launches the website URL
   When   User Enters correct ID and Password
    And   User Enters TOTP
    Then  User Click on Login button
    
    
Scenario: Login with Mobile number