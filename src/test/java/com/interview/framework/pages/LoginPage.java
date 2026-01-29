package com.interview.framework.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.interview.framework.utils.DriverFactory;
public class LoginPage {
    WebDriver driver = DriverFactory.getDriver();
    By username = By.xpath("//input[contains(@id,'user')]");
    By password = By.xpath("//input[contains(@type,'password')]");
    By loginBtn = By.xpath("//button[contains(@class,'radius')]");
    By errorMsg = By.xpath("//div[contains(@class,'error')]");
    public LoginPage(WebDriver driver2) {
        //TODO Auto-generated constructor stub
    }
    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }
    public String getErrorMessage() {
        return driver.findElement(errorMsg).getText();
    }
}
