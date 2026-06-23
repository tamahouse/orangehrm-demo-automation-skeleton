package pages.installer;

import base.BasePage;
import core.config.ConfigLoader;
import core.constants.ConfigKeys;
import core.constants.UrlPaths;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class InstallerDatabaseConfigPage extends BasePage {

    static final By byNextButton = By.xpath("//div[@class='oxd-form-actions orangehrm-installer-page-action']//button[@type='submit']");

    static final By byDbRadioNew = By.xpath("//label[input[@type='radio'][@value='new']]");

    static final By byDbRadioExisting = By.xpath("//label[input[@type='radio'][@value='existing']]");

    @Override
    protected By loadedElement() {
    }

    @Override
    protected String pageUrlPath() {
    }

    @Override
    protected int timeoutSeconds() {
    }

    public InstallerDatabaseConfigPage() {
        super();
    }

    private void clickNextButton() {
    }

    private void clickRadioDbNew() {
    }

    private void clickRadioDbExisting() {
    }

    private void waitForPage() {
    }

    private void setDatabaseHostNameByConfig() {
    }

    private void setDatabaseNameByConfig() {
    }

    private void setDatabaseUsernameByConfig() {
    }

    private void setDatabaseUserPasswordByConfig() {
    }

    public void next() {
    }

    @Step("Insert exist database config and next")
    public void insertExistDatabaseConfigAndNext() {
    }
}
