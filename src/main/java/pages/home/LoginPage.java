package pages.home;

import base.BasePage;
import components.SidePanel;
import core.constants.UrlPaths;
import data.user.LoginUserData;
import io.qameta.allure.Step;
import lombok.Getter;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    By byUsernameInput = By.name("username");

    By byPasswordInput = By.name("password");

    By byLoginButton = By.cssSelector(".orangehrm-login-button");

    //    @Getter
    //    private final SidePanel sidePanel = new SidePanel();
    @Override
    protected By loadedElement() {
    }

    @Override
    protected String pageUrlPath() {
    }

    @Override
    protected int timeoutSeconds() {
    }

    public LoginPage() {
        super();
    }

    private void setUsername(String value) {
    }

    private void setPassword(String value) {
    }

    private void clickLoginButton() {
    }

    @Step("Login with user: {loginUserData}")
    public HomePage login(LoginUserData loginUserData) {
    }

    public void waitForPage() {
    }
}
