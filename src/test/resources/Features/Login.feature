Feature: Login validation

 Background: Launch the Application
 Given Launch the Facebook Application "https://www.facebook.com/"

Scenario: Create a Account in facebook
  When Enter Mailid
  Then Enter password
  And user clicks on login
  
Scenario: create Valid facebook account
	When  user clicks on Create a new account with one dim map
	And user enters signup details 
	
	|First name|gokila|
	|Surname|ragu|
	|Day|10|
	|Month|dec|
	|Year|1995|
	|Gender|Female|
	|Email|gokilamailu@gmail.com|
	|Password|rudhu080722|
	
Scenario Outline: create Valid facebook account
	When  user clicks on Create a new account with one dim map
	And user enters first name "<First name>"
    And user enters last name "<Surname>"
    And user enters date of birth day "<Day>"
    And user enters date of birth month "<Month>"
    And user enters date of birth year "<Year>"
    And user selects gender "<Gender>"
    And user enters email "<Email>"
    And user enters password "<Password>"
    Then account should be created

  Examples:
    | First name | Surname      | Day | Month | Year | Gender | Email                   | Password      |
    | surekha     | Rajendran   | 1   | dec   | 1995 | Female | gokila12345@gmail.com   | pass123       |
    
Scenario: create facebook account
	When  user clicks on Create a new account with one dim list
	And enter the user detail to signup
	
    | Rudhu|
    | R.G |
    | 8 |
    | Jul |
    | 2022 |
    | Male |
    | rudhu@gmail.com |
    | 1234567890 |


Scenario Outline: Create multiple FB users account 
   When  user clicks on Create a new account 
   When user enters user details "<userdatas>"  
   And  user account should be created successfully

    Examples:
      |userdatas|
      |Gokila,R,10,May,1995,Female,Gokila123@gmail.com,Gokila@123 |
	  |Rudhu,R,8,Jul,2022,Male,rudhu123@gmail.com,rudhu@123 |
	  |Tanu,v,17,Jan,2014,Female,Tanu123@gmail.com,tanu@123|
      |Jashu,v,16,Jun,2022,Male,Jashu123@gmail.com,jashu@123 |
      
      
      
      
   Scenario Outline: Create multiple FB users account 
   When  user clicks on Create a new account 
   When user enters user details "<First name>"  "<Surname>" "<Day>" "<Month>" "<Year>" "<Gender>" "<Email>" "<Password>"
   And  user account should be created successfully

    Examples:
      | First name | Surname      | Day | Month | Year | Gender | Email                   | Password    |
      |Gokila      |R             |10   |May    |1995  |Female  |Gokila123@gmail.com      |Gokila@123   |
	  |Rudhu       |R             |8    |Jul    |2022  |Male    |rudhu123@gmail.com       |rudhu@123    |
	  |Tanu        |v             |17   |Jan    |2014  |Female  |Tanu123@gmail.com        |tanu@123     |
      |Jashu       |v             |16   |Jun    |2022  |Male    |Jashu123@gmail.com       |jashu@123    |
      
      
      
      
 

