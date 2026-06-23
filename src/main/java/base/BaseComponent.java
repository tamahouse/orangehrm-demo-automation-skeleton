package base;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicReference;

public class BaseComponent extends BaseUI {

    private final By byFormSpinner = By.xpath("//form/div[contains(@class,'oxd-form-loader')]");

    private final By byTableSpiner = By.xpath("//*[@role='table']/div[contains(@class,'oxd-table-loader')]");

    protected void waitForFormSpinnerStabled() {
    }

    protected void waitForTableSpinnerStabled() {
    }

    protected void waitForSpinnerStabled(By bySpinner) {
    }
}
