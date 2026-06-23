package tests;

import base.BaseTest;
import common.Assertion;
import core.constants.UrlPaths;
import core.driver.DriverManager;
import factory.user.LoginUserDataFactory;
import org.testng.annotations.Test;
import pages.home.LoginPage;
import static org.assertj.core.api.Assertions.assertThat;

public class LoginTest extends BaseTest {

    @Test(groups = { "regression" })
    public void should_successful_login_with_installer_admin_data() {
    }
}
