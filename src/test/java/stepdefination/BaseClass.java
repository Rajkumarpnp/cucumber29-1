package stepdefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BaseClass {
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	
	
	@Given("Navigate the browser then open webpage")
	public void navigateTheBrowserThenOpenWebpage() {
	  driver = new ChromeDriver();
	  
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	}
	@Given("click the username  textbox then should be enetred username as {string}")
	public void clickTheUsernameTextboxThenShouldBeEnetredUsernameAs(String username) {
	driver.findElement(By.xpath("//input[@name ='username']")).sendKeys(username);
		
	}
	   
	@Given("clcik the passward textbox then should be eneterd username as  {string}")
	public void clcikThePasswardTextboxThenShouldBeEneterdUsernameAs(String passward) {
	 driver.findElement(By.xpath("//input[@name ='password']")).sendKeys(passward);
	
	}
	@When("click the login button should be click")
	public void clickTheLoginButtonShouldBeClick() {
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	
	}
	@Then("its show error invalid creditionals")
	public void itsShowErrorInvalidCreditionals() {
		 driver.findElement(By.xpath("//p[text()='Invalid credentials']"));
		
	  
	}

}
