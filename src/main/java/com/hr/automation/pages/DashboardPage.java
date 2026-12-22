package com.hr.automation.pages;
import org.openqa.selenium.*;
public class DashboardPage extends BasePage {
 public DashboardPage(WebDriver driver){super(driver);}
 public boolean isLoaded(){return waitForVisible(By.cssSelector(".oxd-topbar-header-breadcrumb h6")).getText().equalsIgnoreCase("Dashboard");}
 public boolean hasMenu(String name){return !driver.findElements(By.xpath("//span[normalize-space()="+xpathLiteral(name)+"]")).isEmpty();}
 public void logout(){safeClick(By.cssSelector(".oxd-userdropdown-tab"));safeClick(By.xpath("//a[normalize-space()='Logout']"));}
}
