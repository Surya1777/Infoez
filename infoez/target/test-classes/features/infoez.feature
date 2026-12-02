@automation
Feature: infoez web application

  Background:
  Scenario Outline: valid login

    Given the user launch the application
    When the user click the profile button
    And the user click login or register button
    Given the user click login or register button
    And  User enters valid username "<username>" and password "<password>"
    And user click on login button
   
   Examples:
		| username            | password      | 
		| customer@infoez.com | Customer@123  |
		
  @Login
  Scenario Outline: To Verify the valid and invalid login functionality
    Given the user launch the application
    And User is on login page
    When the user enter username "<username>"
    And the user enter password "<password>"
    And user click on login button
    Then the user redirected the home page "<HomePage>"

    Examples:
      | username            | password     | HomePage |
      |                     | 34567        | InValid1 |
      | 12345678            | 12345678     | InValid2 |
      | 12345678            | 123456       | InValid3 |
     #| surya@gmail.com     | 12345678910  | InValid4 |
      | surya               | 11223344     | InValid5 |
      | aryagmail.com       | arya123      | InValid6 |
      | customer@infoez.com | Customer@123 | Valid    |

  @Menu
  Scenario: Verify home page menu navigation
    Given User is on home page
    When User clicks Explore
    And User clicks Nearme
    And User clicks Howitsworks
    Then User clicks pricing

  @Business 
  Scenario Outline: Search for a Business
  Given the user click login or register button
    When User enters valid username and password
    And user click on login button
    And  User is on home page
    And   User clicks Explore
    And  User enter valid business in the search box "<Businessname>"
    And User enter valid Location in the search box "<Location>"
    And User clicks the Search button
    Then search results should be displayed "<Result>"
    
    Examples:
        |   Businessname       |     Location       |     Result     |  
        |      Airtel          |                    |    InValid1    |                       
        |                      |      igfeiuj       |    InValid2    |
        |     gddnndiu         |      sgfdf         |    InValid3    |
        |   Iron peak gym      |                    |     Valid1     |
        |                      |     Bengaluru      |     Valid2     |
        |     Desicrew         |      Chennai       |     Valid3     |

  @explorefilters
  Scenario: Verify Explore filter
    Given User is on Explore
    When User select category
    And User select sortby
    And User select minrating
    And User clicks Verified only
    Then results should be displayed

  @Businesscard
  Scenario: Verify open business
    Given User is on home page
    When User is on Explore
    And User clicks business card
    Then results should be displayed

  @Sendenquiry
  Scenario: Verify the send enquiry
    Given User clicks Explore
    When User clicks business cards
    And User clicks Send enquiry
    And User enters valid name "<Name>"
    And User enters valid email "<Email>"
    And User enters valid phone  "<Phone>"
    And User enters valid message "<Message>"
    And User clicks send enquiry button
    And User Clicks usermenu
    And User clicks Myenquiries
    Then Enquiry send successfully "<Results>"
    
   Examples:
		|   Name     |  Email                    |   Phone         |  Message                     |  Results     |
		|   1234     |  surya@gmail.com          |   9988776655    |  All services are available  |  InValid1    |
		|   arya     |  arya@gmail               |   9988776655    |  All services are available  |  InValid2    | 
		|   KK       |  kk@gmail.com             |   9988          |  All services are available  |  InValid3    |
		|   Suresh   |  suresh@gmail.com         |   9988776655    |                              |  InValid4    |
		|            |  surya@gmail.com          |   9988776655    |  All services are available  |  InValid5    |  
		|   Karthi   |                           |   9988776655    |  All services are available  |  InValid6    |
		|   Hari     |  hari@gmail.com           |   9988776655    |  All services are available  |  InValid7    |
		|   Surya    |  surya@gmail.com          |   9988776655    |  All services are available  |    Valid     |         

  @save
  Scenario: Verify the save
    Given User is on Explore
    When User clicks business card
    And User clicks save
    And User Clicks usermenu
    And User clicks favorite
    Then results should be displayed

  @claims
  Scenario: Verify the Claims
    Given User is on Explore
    When User clicks business card
    And User Clicks Claims
    And User enter valid Reason
    And User enter valid URL
    And User clicks Submit button
    Then results should be displayed

  @Reviews
  Scenario: Verify the Reviews
    Given User is on Explore
    When User clicks business card
    And User clciks write a review
    And User enter Rating and Comment
    And User clicks Post review
    Then results should be displayed

  @About
  Scenario: Verify the About and services
    Given User is on Explore
    When User clicks business card
    When User clicks About
    And User clicks Services
    Then results should be displayed

  @Nearme
  Scenario: Verify the Nearme Use my location
    Given User is on Nearme
    When User clicks use my location
    Then result should be displayed

  @Howitswork
  Scenario: Verify the How its work
    Given User is on home page
    When User clicks Howitsworks
    And User clicks Start exploring
    And User clicks List your business
    And User enters valid crendentials
  # And User clicks create account
    Then results should be displayed

  @pricing
  Scenario: Verify the Pricing
    Given User is on pricing
    When User clicks Choose the plan
    Then results should be displayed

  @Profile
  Scenario: Verify the Profile
    Given User Clicks usermenu
    When User Clicks profile
    And User enters valid credentials
    And User clicks savechanges
    Then results should be displayed

  @Myreview
  Scenario: Verify the My Review
    Given User Clicks usermenu
    When User Clicks Myreview
    And User check and delete review
    Then results should be displayed
