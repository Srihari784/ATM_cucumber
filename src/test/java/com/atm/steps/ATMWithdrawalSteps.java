package com.atm.steps;
 
import com.atm.util.ATMUtil;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
 
public class ATMWithdrawalSteps {
 
    private ATMUtil atm;
    private String transaction; // "success" or "fail"
    private int finalBalance;
 
    @Before
    public void setup() {
        atm = new ATMUtil();
       
        transaction = "";
        finalBalance = 0;
    }
 
    @Given("my account balance is {int}")
    public void my_account_balance_is(Integer balance) {
        atm.setBalance(balance);
    }
 
    @When("I try to withdraw {int}")
    public void i_try_to_withdraw(Integer amount) {
        ATMUtil.TransactionResult result = atm.attemptWithdraw(amount);
        transaction = result.success ? "success" : "fail";
        finalBalance = result.newBalance;
    }
 
    @Then("the transaction should be {word}")
    public void the_transaction_should_be(String expectedStatus) {
        Assert.assertEquals(
            transaction.toLowerCase(),
            expectedStatus.toLowerCase(),
            "Transaction status mismatch"
        );
    }
 
    @And("my final balance should be {int}")
    public void my_final_balance_should_be(Integer expectedFinalBalance) {
        Assert.assertEquals(
            finalBalance,
            expectedFinalBalance.intValue(),
            "Final balance mismatch"
        );
    }
}