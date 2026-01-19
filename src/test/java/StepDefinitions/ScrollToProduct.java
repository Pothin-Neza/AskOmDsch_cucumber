package StepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static junit.framework.TestCase.assertTrue;
import static StepDefinitions.Hooks.driver;

public class ScrollToProduct {

    private String productName;

    @When("I scroll to the product {string}")
    public void i_scroll_to_the_product(String productName) {

        WebElement product = driver.findElement(By.partialLinkText(productName));
        String script = "arguments[0].scrollIntoView()";

        var jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript(script, product);
    }
    @When("I click on the product {string} to view its details")
    public void i_click_on_the_product_to_view_its_details(String string) {
        driver.findElement(By.linkText(string)).click();
        this.productName = string;
    }
    @When("I add the product to the cart")
    public void i_add_the_product_to_the_cart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector(".single_add_to_cart_button")
        ));
        addToCartBtn.click();
    }

    @Then("I should see the confirmation message that the product has been added to the cart")
    public void i_should_see_the_confirmation_message_that_the_product_has_been_added_to_the_cart() {
        WebElement message = driver.findElement(By.cssSelector(".woocommerce-message"));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(message));

        String text = message.getText();
        assertTrue(text.contains(" has been added to your cart"));
    }
}
