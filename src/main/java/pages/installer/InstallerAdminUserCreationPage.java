package pages.installer;

import base.BasePage;
import core.constants.UrlPaths;
import data.installer.InstallerAdminData;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class InstallerAdminUserCreationPage extends BasePage {

    By byNextButton = By.xpath("//button[@type='submit']");

    @Override
    protected By loadedElement() {
    }

    @Override
    protected String pageUrlPath() {
    }

    @Override
    protected int timeoutSeconds() {
    }

    public InstallerAdminUserCreationPage() {
        super();
    }

    private void waitForPage() {
    }

    private void setEmployeeName(String value) {
    }

    private void setLastName(String value) {
    }

    private void setEmail(String value) {
    }

    private void setContactNumber(String value) {
    }

    private void setAdminUsername(String value) {
    }

    private void setPassword(String value) {
    }

    private void setConfirmPassword(String value) {
    }

    private void clickNextButton() {
    }

    @Step("Fill Admin Data and Next")
    public void fillAdminDataAndNext(InstallerAdminData installerAdminDataSet) {
    }
}
