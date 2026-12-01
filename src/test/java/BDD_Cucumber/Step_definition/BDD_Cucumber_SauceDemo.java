package BDD_Cucumber.Step_definition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class BDD_Cucumber_SauceDemo {

    WebDriver driver;
    WebDriverWait wait;

   @Given("I open the Sauce Demo Login page")

    public void iopenthesaucedemologinpage(){

       driver = new ChromeDriver();

       wait = new WebDriverWait(driver, Duration.ofSeconds(3));

       driver.manage().window().maximize();

       driver.get("https://www.saucedemo.com/");
   }
   @When("I enter username {string} and password {string}")

    public void ienter_username_password(String username, String password){

       WebElement validlogin = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));

       validlogin.sendKeys(username);

       WebElement validpassword = wait.until((ExpectedConditions.visibilityOfElementLocated(By.id("password"))));

       validpassword.sendKeys(password);

   }

   @And("Click the Login Button")

    public void click_login_button(){

       wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button"))).click();
   }

    @Then("I should see the product page")

    public void productpage(){

       WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));

       title.getText();

       System.out.println("The title of the product page:" + title.getText());

        Assert.assertEquals(title.getText(), "Products");

        driver.quit();

    }

    @Then("I should see an error")

    public void errormessage(){

       WebElement error=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[@data-test='error']")));

       error.getText();

       System.out.println("Errormessage:" + error.getText());

        Assert.assertFalse(error.getText().isEmpty());
        driver.quit();

    }

}
