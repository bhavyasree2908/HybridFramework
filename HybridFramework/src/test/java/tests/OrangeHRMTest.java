package tests;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.OrangeHRMPage;

public class OrangeHRMTest extends BaseTest {

    @Test
    public void OrangeHRMTest() throws InterruptedException {
    	test = extent.createTest("Orange HRM Login Test");
        log.info("Starting Orange HRM Login Test");
        String username="Admin";
        String password="admin123";
        String firstname="Bhavya";
        String middlename="Sree";
        String lastname="Test";
        
        OrangeHRMPage logintest = new OrangeHRMPage(driver);
        Thread.sleep(5000);
        log.info("Entering username");
        logintest.enterUsername(username);
        log.info("Entering password");
        logintest.enterPassword(password);
        log.info("Clicking login button");
        logintest.clickLogin();
        log.info("Clicking PIM button");
        logintest.clickPIM();
        Thread.sleep(5000);
        log.info("Clicking Save button");
        logintest.clickSave();
        Thread.sleep(5000);
        log.info("Clicking PIM button");
        logintest.clickPIM();
        logintest.entersearch(firstname);
        Thread.sleep(5000);
       
        
        test.pass("Login successfull");
        log.info("Login successfull");
    }
}
