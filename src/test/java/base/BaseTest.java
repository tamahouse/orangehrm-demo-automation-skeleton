package base;

import api.common.SessionCookiesManager;
import common.TestListener;
import core.config.ConfigLoader;
import core.driver.DriverFactory;
import core.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import java.sql.Driver;

@Listeners({ TestListener.class })
public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
    }
}
