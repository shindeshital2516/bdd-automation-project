 package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;

public class GoogleSearchSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @Given("I open Google")
    public void iOpenGoogle() {
        driver.get("https://www.google.com");
    }

    @When("I search for {string}")
    public void iSearchFor(String searchText) {
        By searchBox = By.name("q");

        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox))
                .sendKeys(searchText);

        driver.findElement(searchBox).submit();
    }

    @Then("Google search results should be displayed")
    public void googleSearchResultsShouldBeDisplayed() {
        wait.until(ExpectedConditions.titleContains("ganapatiimages"));

        Assert.assertTrue(
                driver.getTitle().toLowerCase().contains("ganapatiimages")
        );
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}