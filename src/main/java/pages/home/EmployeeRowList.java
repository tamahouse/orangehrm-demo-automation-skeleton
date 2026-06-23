package pages.home;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class EmployeeRowList extends EmployeeRow {

    By byFirstName = By.xpath("(.//div[@role='cell'])[3]/div");

    By byLastName = By.xpath("(.//div[@role='cell'])[4]/div");

    public EmployeeRowList(WebElement rowElement) {
        super(rowElement);
    }

    @Override
    public String getFirstName() {
    }

    @Override
    public String getLastName() {
    }
}
