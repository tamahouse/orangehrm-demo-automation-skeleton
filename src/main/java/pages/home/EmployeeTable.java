package pages.home;

import base.BaseComponent;
import data.user.EmployeeSummary;
import org.openqa.selenium.By;
import java.util.List;

public class EmployeeTable extends BaseComponent {

    By byRowGroup = By.xpath("//div[@role='rowgroup']/div");

    boolean isCard;

    List<EmployeeRow> employeeRow;

    public EmployeeTable() {
        waitForTableSpinnerStabled();
        this.isCard = driver.findElement(byRowGroup).getAttribute("class").contains("mobile");
    }

    static By byEmployeeRow(String... employeeId) {
    }

    public List<EmployeeRow> getEmployeeRows() {
    }

    public EmployeeRow getEmployeeRow(String employeeId) {
    }

    public EmployeeSummary getEmployeeSummary(String employeeId) {
    }
}
