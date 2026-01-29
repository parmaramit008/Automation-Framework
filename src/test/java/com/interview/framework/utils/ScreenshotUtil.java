package com.interview.framework.utils;
import java.io.File;
import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;
public class ScreenshotUtil {
    public static String takeScreenshot(WebDriver driver, String name) {
        String path = "screenshots/" + name + ".png";
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileHandler.copy(src, new File(path));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return path;
    }
}
