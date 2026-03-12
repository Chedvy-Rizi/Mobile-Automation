package org.example;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ClockPage {

    public ClockPage(AndroidDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id="com.google.android.deskclock:id/action_bar_title")
    private WebElement pageLoad;

    @AndroidFindBy(id="com.google.android.deskclock:id/tab_menu_timer")
    private WebElement timerElement;

    @AndroidFindBy(id="com.google.android.deskclock:id/timer_setup_digit_2")
    private WebElement digit2;

    @AndroidFindBy(id="com.google.android.deskclock:id/timer_setup_digit_5")
    private WebElement digit5;

    @AndroidFindBy(id="com.google.android.deskclock:id/timer_setup_digit_8")
    private WebElement digit8;

    @AndroidFindBy(id="com.google.android.deskclock:id/timer_setup_time")
    private WebElement timer_setup_time;

    @AndroidFindBy(accessibility = "Start")
    private WebElement startTimer;

    @AndroidFindBy(id="com.google.android.deskclock:id/timer_text")
    private WebElement timeInClock;

    public boolean checkLoad(){
        return pageLoad.isDisplayed();
    }
    public void clickTimer(){
        timerElement.click();
    }
    public void setTimer(){
        digit2.click();
        digit5.click();
        digit8.click();
    }
    public String titleTimer(){
        return timer_setup_time.getText();
    }
    public void clickOnStartTimer(){
        startTimer.click();
    }
    public String textInClick(){
        return timeInClock.getText();
    }
}
