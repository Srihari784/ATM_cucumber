Feature: ATM Withdrawal Testing
Scenario Outline: withdraw money from ATM
 
Given: my account balance is <balance>
When: I try to withdraw <withdrawamount>
Then:the transaction should be <status>
And:my final balance should be <finalbalance>
 
Examples:
 
|balance  |withdrawamount|status  |finalbalance|
| 5000    |      1500    |success |  3500      |
| 2000    |		2500	 |fail    |  2000      |
|1000     |1000          |success |0           |
