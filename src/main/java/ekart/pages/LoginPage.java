package ekart.pages;

import ekart.base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseTest {


    public LoginPage() {

        PageFactory.initElements(driver, this);

    }


    @FindBy(id = "user-name")
    WebElement username;

    @FindBy(id = "password")
    WebElement user_password;

    @FindBy(id = "login-button")
    WebElement login_button;

    public void loginApplication(String user, String password) {

        username.sendKeys(user);
        user_password.sendKeys(password);
        login_button.click();

    }
}
