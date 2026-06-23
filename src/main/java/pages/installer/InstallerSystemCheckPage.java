package pages.installer;

import base.BasePage;
import core.constants.UrlPaths;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class InstallerSystemCheckPage extends BasePage {

    private final By byNextButton = By.xpath("//button[@type='button'][contains(.,'Next')]");

    @Override
    protected By loadedElement() {
    }

    @Override
    protected String pageUrlPath() {
    }

    @Override
    protected int timeoutSeconds() {
    }

    public InstallerSystemCheckPage() {
        super();
    }

    private void clickNextButton() {
    }

    private void waitForPage() {
    }

    @Step("Click next button on System check Screen")
    public void next() {
    }
}
