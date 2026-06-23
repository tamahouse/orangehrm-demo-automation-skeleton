package pages.home;

import base.BasePage;
import components.SidePanel;
import core.constants.UrlPaths;
import lombok.Getter;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    @Getter
    private final SidePanel sidePanel = new SidePanel();

    @Override
    protected By loadedElement() {
    }

    @Override
    protected String pageUrlPath() {
    }

    @Override
    protected int timeoutSeconds() {
    }

    public HomePage() {
        super();
    }

    public void waitForPage() {
    }
}
