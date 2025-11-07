package lh.auto.screen;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.autoutils.action.SwipeHandler;
import org.autoutils.context.ContextSwitcher;
import org.autoutils.detection.ElementFinder;
import org.autoutils.visibility.VisibilityHandler;
import org.autoutils.wait.WaitManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BaseScreen {

    protected AppiumDriver mobileDriver;
    protected VisibilityHandler visibilityHandler;
    protected SwipeHandler swipeHandler;
    protected ElementFinder elementFinder;
    protected ContextSwitcher contextSwitcher;

    public BaseScreen(AppiumDriver mobileDriver) {
        this.mobileDriver = mobileDriver;
        WaitManager waitManager = WaitManager.getInstance(this.mobileDriver);

        this.visibilityHandler = new VisibilityHandler(mobileDriver, waitManager.getWebDriverWait(), waitManager.getFluentWait());
        this.elementFinder = new ElementFinder(mobileDriver, waitManager.getWebDriverWait());
        this.swipeHandler = new SwipeHandler(mobileDriver);
        this.contextSwitcher = new ContextSwitcher(mobileDriver);
        PageFactory.initElements(new AppiumFieldDecorator(mobileDriver), this);
    }

    public void clickElement(WebElement webElement) {
        WaitManager.getInstance(mobileDriver).getWebDriverWait().until(ExpectedConditions.visibilityOf(webElement));
        WaitManager.getInstance(mobileDriver)
                   .getWebDriverWait()
                   .until(ExpectedConditions.elementToBeClickable(webElement));
        webElement.click();
    }

    public void sendKeysToElement(WebElement webElement, String value) {
        WaitManager.getInstance(mobileDriver).getWebDriverWait().until(ExpectedConditions.visibilityOf(webElement));
        WaitManager.getInstance(mobileDriver)
                   .getWebDriverWait()
                   .until(ExpectedConditions.elementToBeClickable(webElement));
        webElement.clear();
        webElement.sendKeys(value);
    }
}
