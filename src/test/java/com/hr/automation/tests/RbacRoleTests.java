package com.hr.automation.tests;
import com.hr.automation.base.BaseTest;
import com.hr.automation.driver.DriverFactory;
import com.hr.automation.pages.*;
import com.hr.automation.utils.DataGenerator;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
public class RbacRoleTests extends BaseTest {
 private String first,last,employeeId,username,password;
 @Test(groups={"Smoke","Regression"}) public void essCannotSeeOrOpenAdminAreas(){loginAdmin();first=DataGenerator.firstName();last=DataGenerator.lastName();employeeId=DataGenerator.employeeId();username=DataGenerator.username();password=DataGenerator.strongPassword();PimPage pim=new PimPage(driver);pim.openAddEmployee();pim.createEmployee(first,"",last,employeeId,null);new AdminUserPage(driver).createEssUser(first+" "+last,username,password);dashboardPage.logout();login(username,password);for(String menu:new String[]{"Admin","PIM","Recruitment"})Assert.assertFalse(dashboardPage.hasMenu(menu),menu+" visible to ESS");new AdminUserPage(driver).open();Assert.assertFalse(new AdminUserPage(driver).usersTableVisible());Assert.assertFalse(driver.getCurrentUrl().contains("/admin/viewSystemUsers"));}
 @AfterClass(alwaysRun=true) public void cleanup(){if(employeeId==null&&username==null)return;try{if(driver==null){driver=DriverFactory.createDriver();loginPage=new LoginPage(driver);dashboardPage=new DashboardPage(driver);}if(!driver.getCurrentUrl().contains("auth/login")){try{dashboardPage.logout();}catch(Exception ignored){driver.get(com.hr.automation.config.ConfigReader.baseUrl()+"/web/index.php/auth/login");}}loginAdmin();if(username!=null)new AdminUserPage(driver).deleteUser(username);if(employeeId!=null)new PimPage(driver).deleteEmployeeById(employeeId);}catch(Exception e){Reporter.log("RBAC cleanup failed (employee="+employeeId+", username="+username+"): "+e.getMessage(),true);}finally{DriverFactory.quitDriver();driver=null;}}
}
