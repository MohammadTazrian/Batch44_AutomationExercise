@functional 
Feature: Automation Exercise login testing
Description: User should already have an account in Automation exercise website
#Background:
@TC1 @smoke
Scenario Outline: As a user, I want to login to the Automation Exercise Website with valid credentials,
so that I can use the website for shopping
Given Open the browser
And pass the AutomationExercise URL "<URL>"
When Click on SignUp/Login button
And Enter the email "<email>"
And Enter the password "<password>"
And Click on Login button 
Then validate Login is successful
Given Quit all browser
Examples: 
|URL                                 |email                  |password|
|https://www.automationexercise.com/ |jirusama111@gmail.com  |ps1295ps|