package com.Quantumsoft;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Searchjob {
	
  public WebDriver driver;
  
  public Searchjob( WebDriver driver) {
	  this.driver=driver;
	  PageFactory.initElements(driver, this);
	  
  }
  @FindBy(id="jobRoleInput") WebElement jobrole;
 // @FindBy(id="experience")  WebElement  clickOnexperienceDropdown;
  //@FindBy(id="location") WebElement locationDropdown;
  @FindBy(id="searchButton") WebElement searchbutton;
  
  @FindBy(xpath="//a[@onclick='openModal(event)']") WebElement clickonApply;
  @FindBy(id="firstName") WebElement firstname;
  @FindBy(id="lastName") WebElement lastname;
  @FindBy(name="email") WebElement emailID;
  @FindBy(id="country")WebElement countryname;
  @FindBy(id="mobileNumber") WebElement mobileno;
  @FindBy(id="position") WebElement position;
  @FindBy(xpath="//input[@id='location']")WebElement location;
  @FindBy(id="adminId") WebElement adminID;
  @FindBy(xpath="//input[@id='cv']")WebElement fileInputField;
  @FindBy(xpath="//button[@type='submit']") WebElement submition;
  
 public void searchforjob(String jobl) {
	 jobrole.click();
	 jobrole.sendKeys(jobl);
	 
}
// public void selectEperience(String experiencedropdown) {
//	// clickOnexperienceDropdown.clear();
//	 clickOnexperienceDropdown.click();
//	 
//	    Select experienceSelect = new Select(clickOnexperienceDropdown);
//	    experienceSelect.selectByVisibleText(experiencedropdown);
//	}
// public void selectlocation(String location) {
//	 //locationDropdown.clear();
//	 locationDropdown.click();
//	 
//	 Select locationselect=new Select(locationDropdown);
//	 locationselect.selectByVisibleText(location);
// }
 public void ClickOnsearch() {
	 searchbutton.click();
	 JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 1000)");

	 clickonApply.click();
	
	 
 }
 public void scrolldown() {
	 JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 1000)");
 }
 public void scrollup() {
	 JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, -1000)");
 }
 public void fillup(String firstN,String lastN,String email,String contry,String mobile,String pos,String loc,String adminId) {
	 firstname.sendKeys(firstN);
	 lastname.sendKeys(lastN);
	 emailID.sendKeys(email);
	 countryname.sendKeys(contry);
	 mobileno.sendKeys(mobile);
	 position.sendKeys(pos);
	 location.sendKeys(loc);
	 adminID.sendKeys(adminId);
 }
 public void uploadFile(String filePath) {
     fileInputField.sendKeys(filePath);
 }
 public void submit() {
	 submition.click();
 }

 
}
