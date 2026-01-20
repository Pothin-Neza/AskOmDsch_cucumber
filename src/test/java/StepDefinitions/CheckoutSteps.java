package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import static StepDefinitions.Hooks.driver;

public class CheckoutSteps {
    @Given("I have items in my cart")
    public void i_have_items_in_my_cart() {

        driver.get("https://askomdch.com/");
        driver.findElement(By.xpath("//*[@id=\"post-61\"]/div/div[3]/div/div/ul/li[2]/div[2]/a[2]")).click();

        Actions action = new Actions(driver);
        WebElement cartIcon = driver.findElement(By.cssSelector(".ast-cart-menu-wrap"));
        action.moveToElement(cartIcon).perform();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement viewCartLink = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.linkText("View cart"))
        );

        viewCartLink.click();
    }

    @When("I click the {string}")
    public void i_click_the(String buttonText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".checkout-button"))).click();
    }

    @Then("I should be on the checkout page")
    public void i_should_be_on_the_checkout_page() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/checkout/"));
    }

    @Then("I should see billing details form")
    public void i_should_see_billing_details_form() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("billing_first_name")));
    }
}