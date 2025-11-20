package com.stepdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StepDef {

	WebDriver driver;
	
	@Given("Open the browser")
	public void open_the_browser() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	@Given("pass the AutomationExercise URL {string}")
	public void pass_the_automation_exercise_url(String URL) {
             driver.get(URL);
	}

	@When("Click on SignUp\\/Login button")
	public void click_on_sign_up_login_button() {
		driver.findElement(By.xpath("//i[@class='fa fa-lock']")).click();
	}

	@When("Enter the email {string}")
	public void enter_the_email(String email) {
		driver.findElement(By.xpath("(//input[@name='email'])[1]")).sendKeys(email);
	}

	@When("Enter the password {string}")
	public void enter_the_password(String password) {
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
	}

	@When("Click on Login button")
	public void click_on_login_button() {
		driver.findElement(By.xpath("//*[text()='Login']")).click();
	}

	@Then("validate Login is successful")
	public void validate_login_is_successful() {
		Boolean status = driver.findElement(By.xpath("//*[contains(text(), 'Logout')]")).isDisplayed();
		System.out.println("Log out button there or not = " + status);
	}

	@Given("Quit all browser")
	public void quit_all_browser() {
		driver.quit();
	}

}
