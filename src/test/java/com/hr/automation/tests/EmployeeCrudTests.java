package com.hr.automation.tests;
import com.hr.automation.base.BaseTest;
import com.hr.automation.pages.PimPage;
import com.hr.automation.utils.DataGenerator;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.AfterClass;
import com.hr.automation.driver.DriverFactory;
import com.hr.automation.pages.LoginPage;
import com.hr.automation.pages.DashboardPage;
import org.testng.Reporter;
public class EmployeeCrudTests extends BaseTest {
 private final java.util.Set<String> employeeIds=java.util.concurrent.ConcurrentHashMap.newKeySet();
 @Test(groups={"Regression"}) public void createSearchAndDeleteGeneratedEmployee(){loginAdmin();String employeeId=DataGenerator.employeeId();employeeIds.add(employeeId);String first=DataGenerator.firstName(),last=DataGenerator.lastName();PimPage pim=new PimPage(driver);pim.openAddEmployee();pim.createEmployee(first,"",last,employeeId,null);Assert.assertTrue(pim.personalDetailsHeader().contains("Personal Details"));pim.searchEmployee(employeeId);Assert.assertTrue(pim.rowContains(employeeId,first,last));pim.deleteSearchResult();pim.searchEmployee(employeeId);Assert.assertTrue(pim.noRecords());}
 @Test(groups={"Regression"}) public void unsupportedUploadIsRejected() throws Exception {loginAdmin();PimPage pim=new PimPage(driver);pim.openAddEmployee();pim.uploadPhotograph(DataGenerator.unsupportedExecutable().toAbsolutePath().toString());Assert.assertEquals(pim.photographError(),"File type not allowed");}
 @Test(groups={"Regression"}) public void validJpegUploadAllowsEmployeeCreation() throws Exception {loginAdmin();PimPage pim=new PimPage(driver);pim.openAddEmployee();String employeeId=DataGenerator.employeeId();employeeIds.add(employeeId);pim.enterEmployee(DataGenerator.firstName(),"",DataGenerator.lastName(),employeeId);pim.uploadPhotograph(DataGenerator.validJpeg().toAbsolutePath().toString());pim.submitEmployee();Assert.assertTrue(pim.personalDetailsHeader().contains("Personal Details"));}
 @AfterClass(alwaysRun=true) public void cleanup(){if(employeeIds.isEmpty())return;try{if(driver==null){driver=DriverFactory.createDriver();loginPage=new LoginPage(driver);dashboardPage=new DashboardPage(driver);}if(!driver.getCurrentUrl().contains("auth/login")){try{dashboardPage.logout();}catch(Exception ignored){driver.get(com.hr.automation.config.ConfigReader.baseUrl()+"/web/index.php/auth/login");}}loginAdmin();PimPage pim=new PimPage(driver);for(String id:employeeIds)pim.deleteEmployeeById(id);}catch(Exception e){Reporter.log("Employee cleanup failed for generated IDs "+employeeIds+": "+e.getMessage(),true);}finally{DriverFactory.quitDriver();driver=null;}}
}
