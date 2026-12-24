@automation
Feature: infoez web application
		
@Homepage		
  Scenario Outline: Search for a Business
    Given  User is on home page
    When User enter valid business in the search box "<Businessname>"
    And User clicks the home Search button
    Then Homepage search results should be displayed "<Result>"
    
    Examples:
        |       Businessname            |      Result     |  
        |      Airtel                   |     InValid1    |                       
        |     igfeiuj                   |     InValid2    |
        |     gddnndiu                  |     InValid3    |
        |    IronForge Fitness Club     |      Valid1     |
        |     Chennai                   |      Valid2     |
        |     Spice Route Kitchen       |      Valid3     |
