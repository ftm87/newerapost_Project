Feature: US1_Creat
  @US01TC01
  Scenario: TC1_User should be able to create a successful article
    Given go to website
    When Click on the Create button
    And Valid data is entered in the Title section.
    And Valid data is entered in the Content section.
    And Valid data is entered in the Description section
    And category is selected
    And Valid data is entered in the tags section.
    And Privacy part is selected as public
    And The image is added to the Featured Image section.
    And Click on the Publish button
    Then The article is created successfully and the message Post published successfully appears.


   Scenario:The "Publish" button should not be active until all required fields are filled in.

   Given go to website
   When Click on the Create button
   And Valid data is entered in the Title section.
   And Valid data is entered in the Content section.
   And Valid data is entered in the Description section
   And The category part is not selected
   And Valid data is entered in the tags section.
   And Privacy part is selected as public
   And The image is added to the Featured Image section.
   And Click on the Publish button
   Then The article was not created, and the message Post wasn't published successfully appeared.







     Given go to website
     When Click on the Create button
     And Valid data is entered in the Title section.










