package stepDefinations;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.junit.Assert;

public class LoginSteps {

    @Given("user opens the browser")
    public void user_opens_the_browser() {
        // Browser is opened in Hooks (@Before)
    }

    @When("user navigate to SauceDemo")
    public void user_navigate_to_SauceDemo() {
        Hooks.driver.get("https://www.saucedemo.com/");
    }

    @When("user enters username")
    public void user_enters_username() {
        Hooks.driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");
    }

    @When("user enters password")
    public void user_enters_password() {
        Hooks.driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");
    }

    @When("user clicks the login button")
    public void user_clicks_the_login_button() {
        Hooks.driver.findElement(By.id("login-button")).click();
    }

    @Then("user navigate to dashboard")
    public void user_navigate_to_dashboard() {
        String currentUrl = Hooks.driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory"));
    }
}
