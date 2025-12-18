package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class HeadlessTest {
	@Test
	public void headless_test() {
		
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");      // modern headless mode
        options.addArguments("--window-size=1920,1080");

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com/");
        
        
        // Validation
        Assert.assertEquals(driver.getTitle(), "Google");
        
        System.out.println("Login successful");
		
	}
	
}
