package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import static org.junit.Assert.assertTrue;

import java.time.Duration;


public class ProductToCartSteps {

    private WebDriver driver;

    public ProductToCartSteps() {
        this.driver = Hooks.driver;
    }

    @Given("I am viewing the product {string} on the homepage")
    public void i_am_viewing_the_product(String product) {
        driver.get("https://askomdch.com/");
    }

    @When("I click the {string} button")
    public void i_click_the_button(String button) {
        driver.findElement(By.xpath("//*[@id=\"post-61\"]/div/div[3]/div/div/ul/li[2]/div[2]/a[2]")).click();
    }

    @Then("{string} should be added to my cart")
    public void should_be_added_to_my_cart(String product) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement cartMenu = wait.until(ExpectedConditions.elementToBeClickable(By.className("ast-cart-menu-wrap")));
        cartMenu.click();

        WebElement checkoutButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"post-1220\"]/div/div/div/div/div[2]/div/div/a"))
        );

        assertTrue("Proceed to checkout button not found", checkoutButton.isDisplayed());
    }
}

