package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.Orange_Page;
import utils.ExcelUtil3;

public class OrangeHRM_Admintest extends BaseTest{
	
	@Test
	public void Admin_test() throws InterruptedException {
		test = extent.createTest("Orange HRM Test1");
        log.info("Starting Orange HRM Test");
        
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        Orange_Page obj = new Orange_Page(driver);
        
        String username = ExcelUtil3.getCellData("Sheet1", 1, 0);
        String password = ExcelUtil3.getCellData("Sheet1", 1, 1);
        //String add_userrole = ExcelUtil3.getCellData("Sheet2", 1, 0);
        String add_empname= ExcelUtil3.getCellData("Sheet2", 1, 1);
        String add_username = ExcelUtil3.getCellData("Sheet2", 1, 2);
        String add_password = ExcelUtil3.getCellData("Sheet2", 1, 3);
        String add_confirmpswrd = ExcelUtil3.getCellData("Sheet2", 1, 4);
        
        //------------------------------------
        log.info("Entering username");
        obj.enterUsername(username);
        log.info("Entering password");
        obj.enterPassword(password);
        log.info("Clicking login button");
        obj.clickLogin();
        
      //------------------------------------
        log.info("clicking Admin");
        obj.clickadmin();
        log.info("Clicking Add");
        obj.clickadd();
        
        //------------------------------------
        log.info("Clicking save");
        obj.clicksave();
        log.info("Verifying Required message is displayed or not");
        Assert.assertTrue(obj.required_msg(),"Required msg is not displayed....");
        
        //--------------------------------------
        log.info("Entering details...");
        obj.clickuserrole();
        obj.employeename(add_empname);
        obj.clickStatus();
        obj.username(add_username);
        obj.password(add_password);
        obj.confirm_password(add_confirmpswrd);
        
        log.info("Clicking save");
        obj.clicksave();
        
        log.info("clicking Admin");
        obj.clickadmin();
        
        //--------------------------------------
        obj.username(add_username);
        obj.clickuserrole();
        obj.employeename(add_empname);
        obj.clickStatus();
        obj.clicksearch();
        
       Assert.assertTrue(obj.records(),"User record not found");
        
        
        
        
        
	}
	

}
