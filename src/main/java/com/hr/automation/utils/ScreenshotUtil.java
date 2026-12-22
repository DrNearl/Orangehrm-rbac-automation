package com.hr.automation.utils;

import com.hr.automation.driver.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ScreenshotUtil {
    private ScreenshotUtil() {}
    public static byte[] captureBytes() { return ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES); }
    public static Path save(String name) throws IOException {
        Path dir = Path.of("target", "screenshots"); Files.createDirectories(dir);
        Path path = dir.resolve(name.replaceAll("[^A-Za-z0-9._-]", "_") + ".png");
        Files.write(path, captureBytes()); return path;
    }
}
