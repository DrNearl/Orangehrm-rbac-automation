package com.hr.automation.tests;
import com.fasterxml.jackson.databind.*;
import com.hr.automation.base.BaseTest;
import com.hr.automation.config.ConfigReader;
import com.hr.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.*;
import java.io.InputStream;
import java.util.*;
public class AuthTests extends BaseTest {
 @Test(groups={"Smoke","Regression","CI"}) public void validAdminLogin(){loginAdmin();Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard/index"));Assert.assertTrue(dashboardPage.hasMenu("Admin"));}
 @DataProvider(name="invalidLogins") public Object[][] invalidLogins() throws Exception {try(InputStream in=getClass().getClassLoader().getResourceAsStream("testdata.json")){JsonNode cases=new ObjectMapper().readTree(in).path("invalidLoginCases");Object[][] data=new Object[cases.size()][4];for(int i=0;i<cases.size();i++){JsonNode n=cases.get(i);data[i]=new Object[]{n.path("username").asText(),n.path("password").asText(),n.path("expected").asText(),n.path("validation").asBoolean(false)};}return data;}}
 @Test(dataProvider="invalidLogins",groups={"Regression","CI"}) public void invalidLoginShowsValidation(String user,String pass,String expected,boolean validation){LoginPage p=loginPage.open(ConfigReader.baseUrl());p.login(user,pass);if(validation)Assert.assertEquals(p.validationMessages(),java.util.List.of("Required","Required"));else Assert.assertEquals(p.errorMessage(),expected);}
 @Test(groups={"Regression","CI"}) public void logoutAndBackDoesNotRestoreDashboard(){loginAdmin();dashboardPage.logout();driver.navigate().back();driver.navigate().to(ConfigReader.baseUrl()+"/web/index.php/dashboard/index");new org.openqa.selenium.support.ui.WebDriverWait(driver,java.time.Duration.ofSeconds(15)).until(d->loginPage.isDisplayed());Assert.assertFalse(driver.getCurrentUrl().contains("/dashboard/index"),"Protected dashboard remained accessible after logout");}
}
