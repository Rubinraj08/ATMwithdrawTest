Feature: ATM Withdrawal Testing
 
Scenario Outline: Withdraw money from ATM
 
Given: my account balance is <balance>
When: I try to withdraw <withdrawAmount>
Then: the transaction should be <status>
And: my final balance should be <finalBalance>
 
Examples:
 
|balance	|withdrawAmount	|status 	|finalBalance|
|5000		|1500			|Success	|3500		 |
|2000		|2500			|Fail		|2000	     |
|1000		|1000			|Success	|0           |
|100        |1000           |Fail       |100         |