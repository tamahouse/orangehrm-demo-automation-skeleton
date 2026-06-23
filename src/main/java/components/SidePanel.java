package components;

import base.BaseComponent;
import core.constants.SideMenuPaths;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import pages.home.PIMMainPage;

public class SidePanel extends BaseComponent {

    private final By byHamburgerMenuIcon = By.cssSelector(".oxd-topbar-header-hamburger");

    private final By bySidePanelToggledCheck = By.tagName("aside");

    private boolean isHidded;

    public SidePanel() {
        isHidded = isHidden();
    }

    private boolean isHidden() {
    }

    private boolean isToggled() {
    }

    private boolean isHamburgerHidden() {
    }

    private void clickHamburgerMenuIcon() {
    }

    private By buttonByPath(String sideMenuPath) {
    }

    private void clickMenu(String sideMenuPath) {
    }

    @Step("Open PIM main page from sideMenu")
    public PIMMainPage openPIMMainPage() {
    }
}
