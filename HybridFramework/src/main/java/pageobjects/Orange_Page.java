package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Orange_Page {
	WebDriver driver;
	WebDriverWait wait;
	public Orange_Page(WebDriver driver) {
		this.driver=driver;
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	//locators
	 By username = By.xpath("//input[@name='username']");
	 By password = By.xpath("//input[@name='password']");
	 By loginBtn = By.xpath("//button[@type='submit']");
	 
	 By adminbtn = By.xpath("//span[text()='Admin']");
	 By addbtn = By.xpath("//button[text()=' Add ']");
	 By savebtn = By.xpath("//button[@type='submit']");
	 By req_msg = By.xpath("//span[text()='Required']");
	 
	 By add_userrole = By.xpath("//label[text()='User Role']/following::div[@class='oxd-select-text-input'][1]");
	 By selectESS = By.xpath("//div[@role='option']//span[text()='ESS']]"); //-->>//div[@role='option']//span[text()='ESS'] --->//div[text()='ESS']
	 
	 By add_empname = By.xpath("//input[@placeholder='Type for hints...']");
	 
	 By add_status = By.xpath("//label[text()='Status']/following::div[1]");
	 By select_enabled = By.xpath("//div[@role='option']//span[text()='Enabled']");//-->> //div[@role='option']//span[text()='Enabled'] ---->>//div[text()='Enabled']
	 
	 By add_username = By.xpath("//label[text()='Username']/following::input");
	 By add_password = By.xpath("//label[text()='Password']//following::input");
	 By add_confirmpswrd = By.xpath("//label[text()='Confirm Password']//following::input");
	 
	 By searchbtn = By.xpath("//button[@type='submit']");
	 
	 By record = By.xpath("//div[@class='oxd-table-card']");
	 
	 //-----------------------------------------------------
	 //login details
	 
	 public void enterUsername(String user){
	    driver.findElement(username).sendKeys(user);
	 }
	 public void enterPassword(String pass){
	    driver.findElement(password).sendKeys(pass);
	 }
	 public void clickLogin(){
	     driver.findElement(loginBtn).click();
	 }
	 //------------------------------------------------------
	 
	 //admin details
	 public void clickadmin() {
		 driver.findElement(adminbtn).click();
	 }
	 public void clickadd() {
		 driver.findElement(addbtn).click();
	 }
	 public void clicksave() {
		 driver.findElement(savebtn).click();
	 }
	 public boolean required_msg() {
		 return driver.findElement(req_msg).isDisplayed();
	 }
	 
	 //details---------------------------------------------
	 public void clickuserrole() {
		 driver.findElement(add_userrole).click();
		 //driver.findElement(selectESS).click();
	     wait.until(ExpectedConditions.elementToBeClickable(selectESS)).click();
	 }
	 
	 public void employeename(String name) {
		 driver.findElement(add_empname).sendKeys(name);
	 }
	 
	 public void clickStatus() {
		 driver.findElement(add_status).click();
		 wait.until(ExpectedConditions.elementToBeClickable(select_enabled)).click();
	 }
	 
	 public void username(String value) {
		 wait.until(ExpectedConditions.visibilityOfElementLocated(add_username)).sendKeys(value);
	 }
	 public void password(String value) {
		 wait.until(ExpectedConditions.visibilityOfElementLocated(add_password)).sendKeys(value);
	 }
	 public void confirm_password(String value) {
		 wait.until(ExpectedConditions.visibilityOfElementLocated(add_confirmpswrd)).sendKeys(value);
	 }
	 
	 public void clicksearch() {
		 driver.findElement(searchbtn).click();
	 }
	 
	 public boolean records() {
		 return wait.until(ExpectedConditions.visibilityOfElementLocated(record)).isDisplayed();
	 }

}
