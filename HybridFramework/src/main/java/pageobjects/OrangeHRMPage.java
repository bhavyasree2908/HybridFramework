package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class OrangeHRMPage {
	WebDriver driver;
    public OrangeHRMPage(WebDriver driver){
        this.driver = driver;
    }
    //Locators
    
    By username = By.xpath("//input[@name='username']");
    By password = By.xpath("//input[@name='password']");
    By loginBtn = By.xpath("//button[@type='submit']");
    By PIMBtn = By.xpath("//div[@class='oxd-sidepanel-body']//li[2]");
    By adduser = By.xpath("//div[@class='orangehrm-header-container']//button[1]");
    By firstname = By.xpath("//input[@name='firstName']");
    By middlename = By.xpath("//input[@name='middleName']");
    By lastname = By.xpath("//input[@name='lastName']");
    By savebtn = By.xpath("//button[@type='submit']");
    By searchname = By.xpath("//input[@placeholder='Type for hints...']"); //or //div[contains(@class,'oxd-table-cell') and contains(normalize-space(.),'kavin')]
    public void enterUsername(String user){
        driver.findElement(username).sendKeys(user);
    }
    public void enterPassword(String pass){
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin(){
        driver.findElement(loginBtn).click();
    }
    public void clickPIM(){
        driver.findElement(PIMBtn).click();
    }
    public void clickAddUser(){
        driver.findElement(adduser).click();
    }
    public void enterFirstName(String user){
        driver.findElement(firstname).sendKeys(user);;
    }
    public void enterMiddleName(String user){
        driver.findElement(middlename).sendKeys(user);;
    }
    public void enterLastName(String user){
        driver.findElement(lastname).sendKeys(user);;
    }
    public void clickSave(){
        driver.findElement(savebtn).click();
    }
    public void entersearch(String name){
      driver.findElement(searchname).sendKeys(name);;
    }
   
   
}
