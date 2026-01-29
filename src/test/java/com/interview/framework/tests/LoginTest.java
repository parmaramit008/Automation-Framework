package com.interview.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.interview.framework.base.BaseTest;
import com.interview.framework.pages.LoginPage;
import com.interview.framework.utils.DriverFactory;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {
        LoginPage login = new LoginPage(DriverFactory.getDriver());
        login.login(prop.getProperty("username"), prop.getProperty("password"));
        Assert.assertTrue(
            DriverFactory.getDriver().getCurrentUrl().contains("secure")
        );
    }

    @Test
    public void invalidPasswordTest() {
        LoginPage login = new LoginPage(DriverFactory.getDriver());
        login.login(prop.getProperty("username"), "wrongpass");
        Assert.assertTrue(
            login.getErrorMessage().toLowerCase().contains("invalid")
        );
    }
}
