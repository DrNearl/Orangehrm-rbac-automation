package com.hr.automation.pages;
import org.openqa.selenium.*;
public class PimPage extends BasePage {
 public PimPage(WebDriver driver){super(driver);}
 public void openAddEmployee(){driver.get(com.hr.automation.config.ConfigReader.baseUrl()+"/web/index.php/pim/addEmployee");}
 public void enterEmployee(String first,String middle,String last,String id){typeText(By.name("firstName"),first);typeText(By.name("middleName"),middle);typeText(By.name("lastName"),last);typeText(By.xpath("//label[normalize-space()='Employee Id']/../following-sibling::div//input"),id);}
 public void createEmployee(String first,String middle,String last,String id,String photo){typeText(By.name("firstName"),first);typeText(By.name("middleName"),middle);typeText(By.name("lastName"),last);typeText(By.xpath("//label[normalize-space()='Employee Id']/../following-sibling::div//input"),id);if(photo!=null)driver.findElement(By.cssSelector("input[type=file]")).sendKeys(photo);safeClick(By.cssSelector("button[type=submit]"));waitForLoadingSpinnerToDisappear();}
 public void uploadPhotograph(String absolutePath){WebElement file=wait.until(d->d.findElement(By.cssSelector("input[type='file']")));((JavascriptExecutor)driver).executeScript("arguments[0].style.display='block'; arguments[0].style.visibility='visible';",file);file.sendKeys(absolutePath);}
 public void submitEmployee(){safeClick(By.cssSelector("button[type=submit]"));waitForLoadingSpinnerToDisappear();}
 public String photographError(){return waitForVisible(By.cssSelector(".oxd-input-field-error-message")).getText().trim();}
 public void searchEmployee(String id){driver.get(com.hr.automation.config.ConfigReader.baseUrl()+"/web/index.php/pim/viewEmployeeList");By employeeIdField=By.xpath("//label[normalize-space()='Employee Id']/ancestor::div[contains(@class,'oxd-input-group')]//input");if(driver.findElements(employeeIdField).isEmpty()){expandTableFilter("Employee Information");wait.until(d->!d.findElements(employeeIdField).isEmpty());}typeText(employeeIdField,id);safeClick(By.cssSelector("button[type=submit]"));waitForLoadingSpinnerToDisappear();}
 public boolean rowContains(String... values){for(WebElement row:tableRows()){String t=row.getText();boolean yes=true;for(String v:values)yes &= t.contains(v);if(yes)return true;}return false;}
 public void deleteSearchResult(){safeClick(By.cssSelector(".oxd-table-card input[type=checkbox]"));safeClick(By.xpath("//button[.//i[contains(@class,'bi-trash')]]"));safeClick(By.xpath("//button[normalize-space()='Yes, Delete']"));waitForLoadingSpinnerToDisappear();}
 public boolean noRecords(){return driver.findElements(By.xpath("//*[contains(normalize-space(),'No Records Found')]")).size()>0;}
 public String personalDetailsHeader(){return waitForVisible(By.xpath("//h6[normalize-space()='Personal Details']")).getText();}
 public void deleteEmployeeById(String id){searchEmployee(id);if(!tableRows().isEmpty())deleteSearchResult();}
}
