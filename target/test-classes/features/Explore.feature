@automation
Feature: infoez web application

@Exploresearch
 Scenario: Exploresearch for a Business
    Given  User is on home page
    When User clicks explore 
    And  User enter invalid and valid business name in the search box "<Businessname>"
    And  User enter invalid and valid business Location in the search box "<Location>"
    And User clicks the Search button
    Then Explore Search results should be displayed "<Result>"		
		
		
		Examples:
        |   Businessname       |     Location       |     Result     |  
        |      Airtel          |                    |    InValid1    |                       
        |                      |      igfeiuj       |    InValid2    |
        |     gddnndiu         |      sgfdf         |    InValid3    |
        |   Iron peak gym      |                    |     Valid1     |
        |                      |     Bengaluru      |     Valid2     |
        |     Desicrew         |      Chennai       |     Valid3     |