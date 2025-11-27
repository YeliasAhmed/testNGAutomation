package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test(description = "TC001 - Verify user can login with valid credentials")
    public void validLoginTest() {
        LoginPage login = new LoginPage(driver);
        login.validLogin(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));
 
    }

    @Test(description = "TC001 - Verify user can login with invalid credentials")
    public void invalidLoginTest() {
        LoginPage login = new LoginPage(driver);
        login.invalidLogin(ConfigReader.getProperty("invalidUsername"), ConfigReader.getProperty("invalidPassword"));

    }

}
