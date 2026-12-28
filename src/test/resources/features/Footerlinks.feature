@automation
Feature: infoez web application

  Background:
  Scenario Outline: valid login

    Given the user launch the application
    And  User click Sign button
    When User enters valid username "<username>" and password "<password>"
    And user click on login button
   
  # Examples:
	#	| username            | password      | 
	#	| customer@infoez.com | Customer@123  |
		

@Footerlinks
  Scenario: Verify the footer links are enabled
    Given User is on the home pagee
    When User Click Footer links
    Then Footer link should be enabled
