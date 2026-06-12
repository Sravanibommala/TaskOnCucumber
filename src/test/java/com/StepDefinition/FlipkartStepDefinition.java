package com.StepDefinition;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FlipkartStepDefinition {
	static WebDriver driver;
	WebElement product;
	String heading;
	@Before
	public void launch() {
	    System.out.println("Before Launching");

	}
	@Given("User Launch browser")
	public void user_launch_browser() {
		driver= new ChromeDriver();
	    System.out.println("Chrome Launching");
	}

	@Given("User Login into the flipkart")
	public void user_login_into_the_flipkart() {
	    driver.get("https://www.flipkart.com/");
	    try {
	    	WebElement closeIcon = driver.findElement(By.xpath("//button[text()='X']"));
	    	closeIcon.isDisplayed();
	    	closeIcon.click();
	    }
	    catch(Exception e){
	    	 System.out.println("Login not required");
	    }
	}

	@When("User Search for iPhone17")
	public void user_search_for_i_phone17() {
		WebElement search = driver.findElement(By.name("q"));
		search.sendKeys("iphone17",Keys.ENTER);
		WebElement product= driver.findElement(By.xpath("(//div [contains(text(),'Apple iPhone 17')])[1]"));
		product.click();
		System.out.println("iPhone17 Selected");
	    
	}

	@When("User handling the window")
	public void user_handling_the_window() {
	   String parent= driver.getWindowHandle();
	   Set<String> child =driver.getWindowHandles();
	   for(String x:child) {
		   if(!x.equals(parent)) {
			   driver.switchTo().window(x); 
			   heading= driver.getCurrentUrl();
			   System.out.println("Handled the Window : "+ heading);
		   }
	   }
	}
   
	@Then("User validate the product")
	public void user_validate_the_product() {
		
		   if(heading.contains("iphone17")) {
				System.out.println("Valid Window");
			}else {
				System.out.println("Invalid Window");
			}
	}
   @After
   public void quit() {
     	System.out.println("Quit");
     	driver.close();
     	driver.quit();

}
}
