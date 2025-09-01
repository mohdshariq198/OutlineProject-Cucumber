package StepDefinations;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Steps {
    static WebDriver driver;
    @Given("User is on Home Page")
    public void User_is_on_Home_Page() {
        driver=new ChromeDriver();
        //System.out.println("User is on Homepage");
    }

    @When("User Navigate to LogIn Page")
    public void User_Navigate_to_LogIn_Page() {
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
      //  System.out.println("User is on Login page");
    }

    @When("User enters {string} and {string}")
    public void user_enters_and(String username, String password) {
        driver.findElement(By.id("user-name")).sendKeys( username);
        driver.findElement(By.id("password")).sendKeys(password);

        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();

    }
    @Then("Message displayed Login Successfully")
    public void Message_displayed_Login_Successfully() {
        driver.findElement(By.xpath("//input[@value='Login']")).click();
        //System.out.println("Login successfully");

    }

}
