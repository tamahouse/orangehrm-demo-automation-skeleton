package pages.installer;

import base.BasePage;
import core.constants.UrlPaths;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class InstallerConfirmationPage extends BasePage {

    private final By byInstallButton = By.xpath("//button[@type='submit']");

    @Override
    protected By loadedElement() {
    }

    @Override
    protected String pageUrlPath() {
    }

    @Override
    protected int timeoutSeconds() {
    }

    public InstallerConfirmationPage() {
        super();
    }

    private void waitForPage() {
    }

    private void clickInstallButton() {
    }

    @Step("Click Install Button To Next Page")
    public void next() {
    }
}
