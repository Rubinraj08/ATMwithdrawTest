package atmwithdrawal;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.testng.Assert;

public class ATMWithdrawalSteps {

    // --- Utility fields ---
    private int balance;
    private int withdrawAmount;
    private String status;
    private int finalBalance;

    // --- Hooks ---
    @Before
    public void setUp() {
        System.out.println(">>> Starting ATM Withdrawal Scenario...");
        balance = 0;
        withdrawAmount = 0;
        status = "";
        finalBalance = 0;
    }

    // --- Step Definitions ---
    @Given("my account balance is {int}")
    public void my_account_balance_is(Integer balance) {
        this.balance = balance;
    }

    @When("I try to withdraw {int}")
    public void i_try_to_withdraw(Integer withdrawAmount) {
        this.withdrawAmount = withdrawAmount;

        if (withdrawAmount <= balance) {
            status = "Success";
            finalBalance = balance - withdrawAmount;
        } else {
            status = "Fail";
            finalBalance = balance;
        }
    }

    @Then("the transaction should be {string}")
    public void the_transaction_should_be(String expectedStatus) {
        Assert.assertEquals(status, expectedStatus, "Transaction status mismatch");
    }

    @And("my final balance should be {int}")
    public void my_final_balance_should_be(Integer expectedFinalBalance) {
        Assert.assertEquals(finalBalance, expectedFinalBalance.intValue(), "Final balance mismatch");
    }

    @After
    public void tearDown() {
        System.out.println(">>> Scenario finished. Final balance: " + finalBalance);
    }
}
