package stepDefenition;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver= new ChromeDriver();
	}
	
	@Given("user is on the login page")
	public void user_is_on_the_login_page() {
	   driver.get("https://www.facebook.com");
	}

	@When("user enter username and password")
	public void user_enter_username_and_password() {
	    driver.findElement(By.name("email")).sendKeys("abcd@gmail.com");
	    driver.findElement(By.name("pass")).sendKeys("Abcd@123");
	    
	}

	@When("click login button")
	public void click_login_button() {
	    driver.findElement(By.name("login")).click();
	}

	@Then("user is navigated to the home page")
	public void user_is_navigated_to_the_home_page() {
	    driver.getTitle();
	    
	}


}
