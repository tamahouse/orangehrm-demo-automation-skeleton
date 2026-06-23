package pages.home;

import api.model.filter.EmployeeFilter;
import base.BasePage;
import core.constants.UrlPaths;
import data.user.EmployeeSummary;
import io.qameta.allure.Step;
import lombok.Getter;
import org.openqa.selenium.By;
import java.util.ArrayList;
import java.util.List;

public class PIMMainPage extends BasePage {

    By byAddButton = By.xpath("//div[@class='orangehrm-header-container']//button");

    @Getter
    private EmployeeTable employeeTable = new EmployeeTable();

    @Getter
    private EmployeeTableFilter employeeTableFilter = new EmployeeTableFilter();

    @Override
    protected By loadedElement() {
    }

    @Override
    protected String pageUrlPath() {
    }

    @Override
    protected int timeoutSeconds() {
    }

    public PIMMainPage() {
        super();
    }

    @Step("Click add employee button from PIM main page")
    public PIMAddEmployeePage clickAddButton() {
    }

    @Step("Search employee by filter: ")
    public void filter(EmployeeFilter employeeFilter) {
    }
}
