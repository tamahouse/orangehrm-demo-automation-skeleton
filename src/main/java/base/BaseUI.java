package base;

import core.config.TimeoutConfig;
import core.driver.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public class BaseUI {

    protected WebDriver driver;

    protected WebDriverWait wait;

    public BaseUI() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TimeoutConfig.mediumTimeout()));
    }

    protected void click(By by) {
    }

    protected void setText(By by, CharSequence... keysToSend) {
    }

    protected void select(By byWrapper, String text) {
    }

    protected boolean isSelected(By by) {
    }

    protected By inputByLabel(String label) {
    }

    protected By inputByPlaceholder(String placeholder) {
    }

    protected By inputByName(String name) {
    }

    protected By selectorWrapperByLabel(String label) {
    }

    protected void setSelectorValue(String label, String value) {
    }

    protected String getInputText(By input) {
    }

    protected void waitForTextboxStabled(By firstFormInput) {
    }
}
