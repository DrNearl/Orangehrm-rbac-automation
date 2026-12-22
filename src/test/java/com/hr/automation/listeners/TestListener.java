package com.hr.automation.listeners;
import com.hr.automation.driver.DriverFactory;
import com.hr.automation.utils.ScreenshotUtil;
import io.qameta.allure.Allure;
import org.testng.*;
import java.io.ByteArrayInputStream;
public class TestListener implements ITestListener {
 @Override public void onTestFailure(ITestResult result){try{byte[] bytes=ScreenshotUtil.captureBytes();ScreenshotUtil.save(result.getName());Allure.addAttachment(result.getName()+" failure", "image/png", new ByteArrayInputStream(bytes), ".png");}catch(Exception e){Reporter.log("Unable to capture failure screenshot: "+e.getMessage(),true);}}
}
