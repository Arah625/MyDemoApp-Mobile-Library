package tests;


import lh.auto.screen.nativecontext.Login;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginToAccount extends BaseTest {

    private Login login;

    @Test
    public void successfulLoginToAccount() {

        Assert.assertTrue(catalog.isProductHeaderVisible(), "Products");
        login = catalog.goToLoginScreen();
        Assert.assertTrue(login.isLoginScreenHeaderVisible());
        login.fillUsernameField("bob@example.com");
        login.fillPasswordField("10203040");
        catalog = login.loginButtonClick();
        Assert.assertTrue(catalog.isProductHeaderVisible(), "Products");
        login = catalog.goToLoginScreen();
        Assert.assertFalse(login.isLoginButtonVisible());
    }

    @Test
    public void successfulLoginToAccount2() {
        Assert.assertTrue(catalog.isProductHeaderVisible(), "Products");
        login = catalog.goToLoginScreen();
        Assert.assertTrue(login.isLoginScreenHeaderVisible());
        login.fillUsernameField("validUsername2");
        login.fillPasswordField("validPassword2");
        catalog = login.loginButtonClick();
        Assert.assertTrue(catalog.isProductHeaderVisible(), "Products");
        login = catalog.goToLoginScreen();
        Assert.assertFalse(login.isLoginButtonVisible());
    }
}