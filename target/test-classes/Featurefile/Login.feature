Feature: Login Should be Validited 

Scenario Outline: Check Login Failure Validation 

Given  Navigate the browser then open webpage
And click the username  textbox then should be enetred username as "user"
And clcik the passward textbox then should be eneterd username as  "passward"
When click the login button should be click
Then its show error invalid creditionals

Examples:
|	username	|	passward	|
|	vasanth		|	Vasanth123	|
|	Arun		|	Arun215		|
	