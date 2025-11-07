package lh.auto.screen.component;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import lh.auto.screen.BaseScreen;
import org.openqa.selenium.WebElement;

public class TopNavigatorBar extends BaseScreen {
    @AndroidFindBy(accessibility = "open menu")
    private WebElement hamburgerMenuButton;

    @AndroidFindBy(accessibility = "longpress reset app")
    private WebElement navigationBarTitle;

    @AndroidFindBy(accessibility = "sort button")
    private WebElement sortButton;

    @AndroidFindBy(accessibility = "cart badge")
    private WebElement cartButton;

    public TopNavigatorBar(AppiumDriver appiumDriver) {
        super(appiumDriver);
    }

    public boolean isAppTitleVisible() {
        return visibilityHandler.elementVisibility().isElementVisible(navigationBarTitle);
    }

    public SideNavigationBar hamburgerMenuButtonCLick() {
        clickElement(hamburgerMenuButton);
        return new SideNavigationBar(mobileDriver);
    }

    public TopNavigatorBar sortButtonClick() {
        clickElement(sortButton);
        return this;
    }

}
