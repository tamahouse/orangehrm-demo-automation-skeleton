package pages.home;

import base.BaseComponent;
import org.openqa.selenium.WebElement;

public abstract class EmployeeRow extends BaseComponent {

    WebElement rowElement;

    public EmployeeRow(WebElement rowElement) {
        this.rowElement = rowElement;
    }

    public String getFirstName() {
    }

    public String getLastName() {
    }
}
