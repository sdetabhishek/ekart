package ekart;

import ekart.base.BaseTest;
import ekart.pages.LoginPage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class LoginTest extends LoginPage {


    @Test

    public void validLogin() {

        loginApplication("standard_user", "secret_sauce");

    }
}
