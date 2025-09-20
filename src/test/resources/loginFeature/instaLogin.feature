@smoke
Feature: login in insta 


Background:
Given instagram login page

@regression
Scenario Outline: login to insta loginpage
When user enters "<username>" and "<password>"
And click submit button
Then home page should be displayed 


Examples:

  |username|password|
  |valid|valid|
  |invalid|invalid|
  |valid|invalid|
 






 