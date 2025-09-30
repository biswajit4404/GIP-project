package com.Quantumsoft;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {

	public WebDriver driver;
	
	
	@BeforeClass
	public void setup() {
		driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5000));
		driver.get("http://43.205.94.183:5502/");
		
	}
	
	@AfterClass
	   
	    public void teardown() {
		
	    if (driver != null) {
            driver.quit();
           System.out.println("Browser closed.");
       }
	}
}
