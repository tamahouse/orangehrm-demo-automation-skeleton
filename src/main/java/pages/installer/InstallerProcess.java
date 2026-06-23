package pages.installer;

import base.BasePage;
import core.constants.UrlPaths;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class InstallerProcess extends BasePage {

    private final By byNextButton = By.xpath("//button[not(contains(@style,'display: none'))]");

    @Override
    protected By loadedElement() {
    }

    @Override
    protected String pageUrlPath() {
    }

    @Override
    protected int timeoutSeconds() {
    }

    public InstallerProcess() {
        super();
    }

    private void waitForPage() {
    }

    private void clickNextButton() {
    }

    @Step("Wait for process and next")
    public void waitForProcessAndNext() {
    }
}
