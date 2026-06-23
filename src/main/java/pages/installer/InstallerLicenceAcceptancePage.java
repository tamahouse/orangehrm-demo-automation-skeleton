package pages.installer;

import base.BasePage;
import core.constants.UrlPaths;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class InstallerLicenceAcceptancePage extends BasePage {

    private final By byAcceptanceCheckboxLabel = By.xpath("//div[@class='oxd-checkbox-wrapper']//label");

    private final By byAcceptanceCheckboxInput = By.xpath("//div[@class='oxd-checkbox-wrapper']//input");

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

    public InstallerLicenceAcceptancePage() {
        super();
    }

    private void clickAcceptanceCheckboxLabel() {
    }

    private void clickNextButton() {
    }

    private void checkAcceptanceCheckbox() {
    }

    private void uncheckAcceptanceCheckbox() {
    }

    private void waitForPage() {
    }

    @Step("Check the term and condition checkbox and click next button")
    public void acceptLicenceAndNext() {
    }
}
