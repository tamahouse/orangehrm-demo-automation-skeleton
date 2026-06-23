package pages.home;

import base.BasePage;
import components.SidePanel;
import core.constants.UrlPaths;
import data.user.EmployeeData;
import io.qameta.allure.Step;
import lombok.Getter;
import org.openqa.selenium.By;
import java.util.Base64;

public class PIMDetailsPage extends BasePage {

    @Getter
    private final SidePanel sidePanel = new SidePanel();

    private final EmployeeBaseForm employeeBaseForm;

    public PIMDetailsPage() {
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

    @Step("Get employeeData from edit page")
    public EmployeeData getEmployeeData() {
    }
}
