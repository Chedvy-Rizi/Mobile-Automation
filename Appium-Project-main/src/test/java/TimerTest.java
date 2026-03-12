import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.example.ClockPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Collections;

public class TimerTest {
    static AndroidDriver driver;
    static ClockPage clockElement;
    @BeforeAll
    public static void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setPlatformVersion("16");
        options.setDeviceName("emulator-5554");
        options.setAutomationName("UiAutomator2");
        options.setAppPackage("com.google.android.deskclock");
        options.setAppActivity("com.android.deskclock.DeskClock");
        options.setNoReset(false);
        options.setNewCommandTimeout(Duration.ofSeconds(150));
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
        clockElement=new ClockPage(driver);
    }
    @Test
    public void clockTest() throws InterruptedException {
       Assertions.assertTrue(clockElement.checkLoad());
        clockElement.clickTimer();
        clockElement.setTimer();
        Assertions.assertEquals(clockElement.titleTimer(),"00h 02m 58s");
        clockElement.clickOnStartTimer();
        Thread.sleep(33000);
        Assertions.assertEquals(clockElement.textInClick(),"2:25");
    }
    @AfterEach
    public void closeSite(){
        if(driver!=null)
            driver.quit();
    }
}
