package com.hr.automation.base;
import com.hr.automation.config.ConfigReader;
import com.hr.automation.driver.DriverFactory;
import com.hr.automation.pages.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
public abstract class BaseTest {
 protected WebDriver driver; protected LoginPage loginPage; protected DashboardPage dashboardPage;
 @BeforeMethod(alwaysRun=true) public void start(){driver=DriverFactory.createDriver();loginPage=new LoginPage(driver);dashboardPage=new DashboardPage(driver);}
 protected void loginAdmin(){loginPage.open(ConfigReader.baseUrl()).login(ConfigReader.adminUsername(),ConfigReader.adminPassword());org.testng.Assert.assertTrue(dashboardPage.isLoaded(),"Admin login did not reach the dashboard");}
 protected void login(String user,String pass){loginPage.open(ConfigReader.baseUrl()).login(user,pass);}
 @AfterMethod(alwaysRun=true) public void stop(){try{DriverFactory.quitDriver();}finally{driver=null;}}
}
