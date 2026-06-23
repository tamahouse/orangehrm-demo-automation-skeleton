package pages.home;

import base.BaseComponent;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.FluentWait;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class EmployeeBaseForm extends BaseComponent {

    private final By bySaveButton = By.xpath("//div[@class='oxd-form-actions']//button[@type='submit']");

    protected final By byFirstNameInput = inputByName("firstName");

    private final By byLastNameInput = inputByName("lastName");

    protected final By byEmployeeIdInput = inputByLabel("Id");

    public EmployeeBaseForm() {
        waitForFormSpinnerStabled();
        waitForTextboxStabled(byEmployeeIdInput);
    }

    protected void setFirstName(String firstName) {
    }

    protected void setLastName(String lastName) {
    }

    public void clickSaveButton() {
    }

    protected String getFirstName() {
    }

    protected String getLastName() {
    }

    @Step("Read prefilled employeeId from form input")
    public String getEmployeeId() {
    }
}
