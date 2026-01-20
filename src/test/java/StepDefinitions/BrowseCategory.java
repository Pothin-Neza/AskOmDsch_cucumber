package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static StepDefinitions.Hooks.driver;
import static org.junit.Assert.assertTrue;

public class BrowseCategory {

    private String selectedCategory;

    @Given("I am on the homepage of the application")
    public void i_am_on_the_homepage_of_the_application() {
        driver.get("https://askomdch.com/");
    }
    @When("I click the shop now button")
    public void i_click_the_button() {
        driver.findElement(By.className("wp-block-button__link")).click();
    }

    @When("I select the {string}")
    public void i_select_the_category(String category) {
        Select dropdown = new Select(driver.findElement(By.id("product_cat")));

        String value = category.toLowerCase().replace(" ", "-").replace("'", "");
        dropdown.selectByValue(value);

        this.selectedCategory = value;
    }

    @Then("I should get the products matching the category")
    public void i_should_get_the_products_matching_the_category() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains(selectedCategory));

        String url = driver.getCurrentUrl();
        assertTrue("URL doesn't contain the expected category: " + selectedCategory,
                url.toLowerCase().contains(selectedCategory));
    }

}
