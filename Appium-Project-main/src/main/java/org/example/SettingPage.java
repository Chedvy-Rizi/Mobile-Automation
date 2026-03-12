package org.example;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v85.page.model.FrameResourceTree;
import org.openqa.selenium.support.PageFactory;

public class SettingPage {

    AndroidDriver driver;

    public SettingPage(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id = "com.android.settings:id/collapsing_toolbar")
    private WebElement checkTitleEmulator;

    public void scroll() {
        String scrollCommand = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
                + "new UiSelector().text(\"" + Setting.ABOUT_EMULATED_DEVICE.getDisplayName() + "\"));";
        WebElement targetElement = driver.findElement(AppiumBy.androidUIAutomator(scrollCommand));
        targetElement.click();
    }

    public boolean getTitle() {
        return checkTitleEmulator.isDisplayed();
    }
}
