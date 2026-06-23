package pages.installer;

import base.BasePage;
import core.constants.UrlPaths;
import data.installer.InstallerDatabaseData;
import enums.Language;
import enums.Timezone;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import enums.Country;

public class InstallerInstanceCreationPage extends BasePage {

    private final By nextButton = By.xpath("//button[@type='submit']");

    @Override
    protected By loadedElement() {
    }

    @Override
    protected String pageUrlPath() {
    }

    @Override
    protected int timeoutSeconds() {
    }

    public InstallerInstanceCreationPage() {
        super();
    }

    private void setOrganizationName(String value) {
    }

    private void selectCountry(Country country) {
    }

    private void selectLanguage(Language language) {
    }

    private void selectTimezone(Timezone timezone) {
    }

    private void waitForPage() {
    }

    private void clickNextButton() {
    }

    @Step("Fill instance data and next")
    public void fillInstanceDataAndNext(InstallerDatabaseData installerDatabaseData) {
    }
}
