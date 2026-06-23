package flows;

import core.driver.DriverManager;
import data.installer.InstallerAdminData;
import data.installer.InstallerDatabaseData;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import pages.installer.*;

public class InstallerFlow {

    protected WebDriver driver;

    public InstallerFlow() {
        this.driver = DriverManager.getDriver();
    }

    @Step("Process the installer flow until completed")
    public void completeInstall(InstallerDatabaseData installerDatabaseData, InstallerAdminData installerAdminDataSet) {
    }
}
