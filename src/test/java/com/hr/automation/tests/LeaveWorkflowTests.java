package com.hr.automation.tests;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hr.automation.base.BaseTest;
import com.hr.automation.config.ConfigReader;
import com.hr.automation.driver.DriverFactory;
import com.hr.automation.pages.*;
import com.hr.automation.utils.DataGenerator;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import java.io.InputStream;
import java.time.LocalDate;

public class LeaveWorkflowTests extends BaseTest {
 private String first,last,employeeId,username,password,leaveType;
 private LocalDate from,to; private int leaveDays;
 @Test(groups={"Regression"}) public void essLeaveIsSubmittedApprovedAndBalanceUpdated() throws Exception {
  loginAdmin(); first=DataGenerator.firstName();last=DataGenerator.lastName();employeeId=DataGenerator.employeeId();username=DataGenerator.username();password=DataGenerator.strongPassword();String fullName=first+" "+last;
  try(InputStream in=getClass().getClassLoader().getResourceAsStream("testdata.json")){JsonNode data=new ObjectMapper().readTree(in);leaveType=data.path("leaveType").asText();leaveDays=data.path("leaveDays").asInt();}
  Assert.assertEquals(leaveDays,2,"The Tuesday-Wednesday workflow must request two leave days");
  PimPage pim=new PimPage(driver);pim.openAddEmployee();pim.createEmployee(first,"",last,employeeId,null);
  new AdminUserPage(driver).createEssUser(fullName,username,password);
  LeavePage leave=new LeavePage(driver);leave.assignEntitlement(fullName,leaveType,10);
  double initial=leave.remainingBalance(fullName,leaveType);Assert.assertEquals(initial,10.0,"New entitlement must start at ten days");
  from=nextTuesday();to=from.plusDays(1);
  dashboardPage.logout();login(username,password);leave.openApply();leave.apply(leaveType,from,to);leave.openMyLeave();Assert.assertTrue(leave.pendingVisible(),"Submitted leave should be pending approval");
  dashboardPage.logout();loginAdmin();leave.approveForEmployee(fullName);
  double remaining=leave.remainingBalance(fullName,leaveType);
  Assert.assertEquals(remaining,initial-leaveDays,"Approved leave should reduce entitlement by the requested working days");
 }
 private LocalDate nextTuesday(){LocalDate date=LocalDate.now().plusDays(1);while(date.getDayOfWeek()!=java.time.DayOfWeek.TUESDAY)date=date.plusDays(1);return date;}
 @AfterClass(alwaysRun=true) public void cleanup(){if(employeeId==null)return;try{if(driver==null){driver=DriverFactory.createDriver();loginPage=new LoginPage(driver);dashboardPage=new DashboardPage(driver);}if(!driver.getCurrentUrl().contains("auth/login")){try{dashboardPage.logout();}catch(Exception ignored){driver.get(ConfigReader.baseUrl()+"/web/index.php/auth/login");}}loginAdmin();if(username!=null)new AdminUserPage(driver).deleteUser(username);new PimPage(driver).deleteEmployeeById(employeeId);}catch(Exception e){org.testng.Reporter.log("Leave test cleanup failed for employee "+employeeId+": "+e.getMessage(),true);}finally{DriverFactory.quitDriver();driver=null;}}
}
