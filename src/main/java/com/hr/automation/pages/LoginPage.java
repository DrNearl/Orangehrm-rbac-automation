package com.hr.automation.pages;
import org.openqa.selenium.*;
public class LoginPage extends BasePage {
    private final By username=By.name("username"), password=By.name("password"), submit=By.cssSelector("button[type='submit']"), alert=By.cssSelector(".oxd-alert-content-text"), required=By.cssSelector(".oxd-input-field-error-message");
    public LoginPage(WebDriver driver){super(driver);}
    public LoginPage open(String url){driver.get(url+"/web/index.php/auth/login");return this;}
    public void login(String user,String pass){if(user!=null)typeText(username,user);if(pass!=null)typeText(password,pass);safeClick(submit);}
    public String errorMessage(){return waitForVisible(alert).getText().trim();}
    public String validationMessage(){return waitForVisible(required).getText().trim();}
    public java.util.List<String> validationMessages(){wait.until(org.openqa.selenium.support.ui.ExpectedConditions.numberOfElementsToBeMoreThan(required,0));return driver.findElements(required).stream().map(e->e.getText().trim()).toList();}
    public boolean isDisplayed(){return driver.getCurrentUrl().contains("auth/login")||driver.findElements(username).size()>0;}
}
