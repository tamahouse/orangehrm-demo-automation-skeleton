package base;

import core.constants.Timeout;
import core.driver.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicReference;

public abstract class BasePage extends BaseUI {

    protected abstract By loadedElement() {
    }

    protected abstract String pageUrlPath() {
    }

    protected abstract int timeoutSeconds() {
    }

    public BasePage() {
        super();
        this.waitForPageRedirectStabled();
    }

    public void waitForLoadedElement() {
    }

    protected boolean waitForVisible(By locator, int timeoutSeconds) {
    }

    protected void waitForUrlEndWith(String path) {
    }

    private void waitForPageRedirectStabled() {
    }
}
