package lh.auto.screen.nativecontext;


import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import lh.auto.screen.BaseScreen;
import lh.auto.screen.component.SideNavigationBar;
import lh.auto.screen.component.TopNavigatorBar;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public class Catalog extends BaseScreen {

    private TopNavigatorBar topNavigatorBar;
    private SideNavigationBar sideNavigationBar;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Products']")
    private WebElement productsHeader;

    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[3]/android.widget.ImageView[1]")
    private WebElement twitterIcon;

    public Catalog(AppiumDriver appiumDriver) {
        super(appiumDriver);
        this.topNavigatorBar = new TopNavigatorBar(appiumDriver);
        this.sideNavigationBar = new SideNavigationBar(appiumDriver);
    }

    public boolean isProductHeaderVisible() {
        return visibilityHandler.elementVisibility().isElementVisible(productsHeader);
    }

    public Login goToLoginScreen() {
        topNavigatorBar.hamburgerMenuButtonCLick();
        sideNavigationBar.loginButtonCLick();
        return new Login(mobileDriver);
    }

    public Catalog twitterButtonClick() {
        swipeHandler.swipeUntilElementFound(twitterIcon, "up", Duration.ofSeconds(20));
//        commonMethods.clickElement(twitterIcon);
        return this;
    }
}
