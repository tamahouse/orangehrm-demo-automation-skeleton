package tests;

import api.common.SessionCookiesManager;
import api.model.filter.EmployeeFilter;
import api.services.Service;
import base.BaseTest;
import core.driver.DriverManager;
import data.user.EmployeeData;
import data.user.EmployeeSummary;
import data.user.EmployeeSummaryAPI;
import data.user.LoginUserData;
import factory.user.EmployeeDataFactory;
import factory.user.LoginUserDataFactory;
import org.testng.annotations.Test;
import pages.home.LoginPage;
import pages.home.PIMAddEmployeePage;
import pages.home.PIMDetailsPage;
import pages.home.PIMMainPage;
import common.Assertion;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

public class PIMTest extends BaseTest {

    @Test(groups = { "regression" })
    public void should_successful_create_new_employee() {
    }

    @Test(groups = { "regression" })
    public void should_prefill_employee_data_on_edit_form_after_create_successful() {
    }

    @Test(groups = { "regression" })
    public void should_display_employee_data_on_list_after_create_successful() {
    }
}
