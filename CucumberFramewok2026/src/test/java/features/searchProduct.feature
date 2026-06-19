Feature: Search and Plcae the order for Products
@OfferPage @SmokeTest
Scenario Outline: Search Experience for product search in both Home and Offers page
Given User is on GreenCart Landing page
When User searched with Shortname <Name> and extrasted actual name of the product
Then User searched for <Name> shortname in offers page to check if product exist with same name
And Validate product name in offers page matches with landing page

Examples:
|Name|
|Tom|
#|Beet|