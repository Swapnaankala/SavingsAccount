Feature: Open Savings Account Form
  As a user
  I want to open a savings account
  So that I can submit my application successfully

  Scenario: Successful submission of savings account application
    Given user is on the "Open Savings Account" page
    When user enters full name "SwapnaYadav" under Open Savings Account
    And user enters father name "AnilYadav" under Open Savings Account
    And user enters occupation "Operative Associate" under Open Savings Account
    And user enters company name "Adecco India Privated Limited Company" under Open Savings Account
    And user enters date of birth "11-11-2002" under Open Savings Account
    And user enters email address "swapna@gmail.com" under Open Savings Account
    And user enters mobile number "5787569896" under Open Savings Account
    And user enters residential address "5-224/C, Guntur, AP" under Open Savings Account
    And user enters ID proof "PAN Card" under Open Savings Account
    And user selects account type "Regular Savings" under Open Savings Account
    And user enters initial deposit amount "2500" under Open Savings Account
    And user clicks on Submit Application button under Open Savings Account
    Then the application should be submitted successfully under Open Savings Account
    And a confirmation message should be displayed under Open Savings Account

    
    
        