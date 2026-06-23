package pages.home;

import api.model.filter.EmployeeFilter;
import base.BaseComponent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class EmployeeTableFilter extends BaseComponent {

    private boolean isCollapsed;

    private final By byTableFilterCheck = By.xpath("//*[@class='oxd-table-filter-area']");

    private final By byExpandButton = By.xpath("//*[@class='oxd-table-filter']//button[@type='button']");

    private final By byEmployeeIdFilter = By.xpath("(//*[@class='oxd-table-filter']//input)[2]");

    private final By bySaveButton = By.xpath("//*[@class='oxd-table-filter']//button[@type='submit']");

    public EmployeeTableFilter() {
        this.isCollapsed = isCollapsed();
    }

    private boolean isCollapsed() {
    }

    private void expandTableFilter() {
    }

    private void setEmployeeIdFilter(String employeeId) {
    }

    private void clickSaveButton() {
    }

    @Step("Filter UI by employeeFilter: {employeeFilter} ")
    public EmployeeTable setFilter(EmployeeFilter employeeFilter) {
    }
}
