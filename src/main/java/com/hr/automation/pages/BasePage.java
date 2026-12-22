package com.hr.automation.pages;

import com.hr.automation.config.ConfigReader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected BasePage(WebDriver driver) { this.driver=driver; this.wait=new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.explicitWaitSeconds())); }
    protected WebElement waitForVisible(By by) { return wait.until(ExpectedConditions.visibilityOfElementLocated(by)); }
    protected WebElement waitForClickable(By by) { return wait.until(ExpectedConditions.elementToBeClickable(by)); }
    protected void safeClick(By by) { waitForClickable(by).click(); }
    protected void typeText(By by, String text) { WebElement el=waitForVisible(by); el.click(); el.sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE); if(text!=null) el.sendKeys(text); }
    protected void selectCustomDropdownOption(String label, String optionText) {
        By container=dropdownByLabel(label); safeClick(container);
        By option=By.xpath("//div[contains(@class,'oxd-select-dropdown')]//*[normalize-space()="+xpathLiteral(optionText)+"]");
        try { waitForClickable(option).click(); }
        catch (TimeoutException e) { String matches=driver.findElements(By.cssSelector(".oxd-autocomplete-option")).stream().map(WebElement::getText).toList().toString(); throw new TimeoutException("Autocomplete option '"+optionText+"' was not available. Visible options: "+matches,e); }
    }
    protected void selectAutocompleteOption(String label,String searchText,String optionText) {
        By input=By.xpath("//label[normalize-space()="+xpathLiteral(label)+"]/ancestor::div[contains(@class,'oxd-input-group')]//input");
        typeText(input,searchText);
        By option=By.xpath("//*[contains(@class,'oxd-autocomplete-option') and contains(normalize-space(),"+xpathLiteral(optionText)+")]");
        waitForClickable(option).click();
    }
    protected void waitForLoadingSpinnerToDisappear() { wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-loading-spinner"))); }
    protected String getToastMessage() { return waitForVisible(By.cssSelector(".oxd-toast-content-text")).getText().trim(); }
    protected By dropdownByLabel(String label) { return By.xpath("//label[normalize-space()="+xpathLiteral(label)+"]/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]"); }
    protected List<WebElement> tableRows() { return driver.findElements(By.cssSelector(".oxd-table-card")); }
    protected void expandTableFilter(String title) {
        By header=By.xpath("//*[normalize-space()="+xpathLiteral(title)+"]/ancestor::div[contains(@class,'oxd-table-filter-header')]");
        WebElement section=waitForVisible(header);
        List<WebElement> buttons=section.findElements(By.tagName("button"));
        if(!buttons.isEmpty()) ((JavascriptExecutor)driver).executeScript("arguments[0].click()",buttons.get(0));
    }
    protected static String xpathLiteral(String value) {
        if(!value.contains("'")) return "'"+value+"'";
        if(!value.contains("\"")) return "\""+value+"\"";
        return "concat('"+value.replace("'","',\"'\",'")+"')";
    }
}
