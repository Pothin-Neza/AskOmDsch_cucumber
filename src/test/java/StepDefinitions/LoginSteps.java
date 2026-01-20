package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static StepDefinitions.Hooks.driver;
import static org.junit.Assert.assertTrue;

public class LoginSteps {
    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        driver.get("https://askomdch.com/account/");
    }

    @When("I enter username {string} and password {string}")
    public void i_enter_username_and_password(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @When("I click {string}")
    public void i_click(String string) {
        driver.findElement(By.name("login")).click();
    }

    @Then("I should see {string}")
    public void i_should_see(String expectedText) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement helloMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[@id=\"post-1235\"]/div/div[2]/div/div[2]/div/p[1]")));
        assertTrue(helloMessage.getText().contains("Hello"));
        

        Thread.sleep(5000);
    }
}
