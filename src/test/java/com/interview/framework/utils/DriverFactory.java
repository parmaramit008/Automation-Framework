package com.interview.framework.utils;
import org.openqa.selenium.WebDriver;
public class DriverFactory {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    public static void setDriver(WebDriver driverRef) { driver.set(driverRef); }
    public static WebDriver getDriver() { return driver.get(); }
    public static void removeDriver() { driver.remove(); }
}
