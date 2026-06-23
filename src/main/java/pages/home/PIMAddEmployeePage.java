package pages.home;

import base.BasePage;
import core.constants.UrlPaths;
import data.user.EmployeeData;
import io.qameta.allure.Step;
import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMAddEmployeePage extends BasePage {

    @Getter
    private final EmployeeBaseForm employeeBaseForm;

    public PIMAddEmployeePage() {
        super();
        this.employeeBaseForm = new EmployeeBaseForm();
    }

    @Override
    protected By loadedElement() {
    }

    @Override
    protected String pageUrlPath() {
    }

    @Override
    protected int timeoutSeconds() {
    }

    @Step("Create new employee with data : {employeeData}")
    public PIMDetailsPage createNewEmployee(EmployeeData employeeData) {
    }
}
