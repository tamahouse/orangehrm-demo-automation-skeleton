package pages.home;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class EmployeeRowCard extends EmployeeRow {

    By byFirstName = By.xpath("(.//div[@role='cell'])[3]//*[@class='data']");

    By byLastName = By.xpath("(.//div[@role='cell'])[4]//*[@class='data']");

    public EmployeeRowCard(WebElement rowElement) {
        super(rowElement);
    }

    @Override
    public String getFirstName() {
    }

    @Override
    public String getLastName() {
    }
}
