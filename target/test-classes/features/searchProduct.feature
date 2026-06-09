Feature: Validate Flipkart Application

Background:
When close the login popup window
Then It should navigate to Home page



Scenario: Search for the product
Given Enter product name in search field
When Clicking on Search button
Then Navigate to search result and display list of products


Scenario Outline: filterby brand and extract
Given Clicking on Search button
When select specific brand "<brandName>"
Then select min Price "<min>"
And   select max Price "<max>"
And Select Ram "<ram>"
Then  extract the search result and print 


Examples:
|brandName|min  |max  |ram|
|samsung  |10000|30000|2 GB|


Scenario Outline: compare products
Given Select products to compare <num1>
When click on compare
Then extract the compare result and print 

Examples:
|num1|
|3   |

Scenario: to validate fashion categorys selection
Given move to kids category
When move to Girls Dresses and sort by price
And select dress and click
Then it displays relevant detail and assert title 


Scenario Outline: validate the search functionality with different values
Given Enter "<searchText>" in search field 
When click Search Button
Then It navigate to next page nad display the corresponding page 

Examples:
|searchText|
|Speaker|
|Tv|
|shirt|

@tc001

Scenario: validate addd to functionality 
Given move to home page
When move to Home category 
And move to Decor 
And Select product and select delivery location
And click on Add to cart 
Then open cart and verify the total amount  


Scenario: Search Functioanlity by using Excel sheet
Given Enter saerch text in search field
When click search icon
Then it displays relevant detail and assert title




