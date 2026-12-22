package com.hr.automation.driver;

import com.hr.automation.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public final class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private DriverFactory() {}
    public static WebDriver createDriver() {
        String browser = ConfigReader.browser();
        boolean headless = ConfigReader.headless();
        WebDriver driver;
        if (browser.equals("chrome")) {
            ChromeOptions options = new ChromeOptions();
            if (headless) options.addArguments("--headless=new", "--window-size=1920,1080", "--no-sandbox", "--disable-dev-shm-usage", "--disable-gpu");
            driver = new ChromeDriver(options);
        } else if (browser.equals("edge")) {
            EdgeOptions options = new EdgeOptions();
            if (headless) options.addArguments("--headless=new", "--window-size=1920,1080", "--no-sandbox", "--disable-dev-shm-usage", "--disable-gpu");
            driver = new EdgeDriver(options);
        } else throw new IllegalArgumentException("Unsupported browser '" + browser + "'; use chrome or edge");
        driver.manage().window().maximize();
        DRIVER.set(driver);
        return driver;
    }
    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) throw new IllegalStateException("WebDriver has not been created on this thread");
        return driver;
    }
    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        try { if (driver != null) driver.quit(); } finally { DRIVER.remove(); }
    }
}
