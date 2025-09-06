Feature: Login with Valid Credentials

  @sanity @regression
  Scenario: Successful Login with Valid Credentials
    Given the user navigates to login page
    When user enters email as "toabhijnan2002@gmail.com" and password as "blackstar123"
    And the user clicks on the Login button
    Then the user should be redirected to the MyAccount Page
    
#@regression
 # Scenario Outline: Login Data Driven
  #  Given the user navigates to login page
   # When user enters email as "<email>" and password as "<password>"
    #And the user clicks on the Login button
    #Then the user should be redirected to the MyAccount Page

    #Examples: 
     # | email                	    | password |
      #| pavanol@gmail.com 	      | test123  |
      #| toabhijnan2002@gmail.com | blackstar123 |
