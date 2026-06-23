package pages.installer;

import base.BasePage;
import core.constants.UrlPaths;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class InstallerWelcomePage extends BasePage {

    private final By byNextButton = By.xpath("//div[@class='oxd-form-actions orangehrm-installer-page-action']//button[@type='submit']");

    @Override
    protected By loadedElement() {
    }

    @Override
    protected String pageUrlPath() {
    }

    @Override
    protected int timeoutSeconds() {
    }

    public InstallerWelcomePage() {
        super();
    }

    private void clickNextButton() {
    }

    private void waitForPage() {
    }

    @Step("Click next button on installer welcome page")
    public void next() {
    }
}
