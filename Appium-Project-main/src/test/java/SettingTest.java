import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.example.ClockPage;
import org.example.SettingPage;
import org.junit.jupiter.api.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class SettingTest {
    static AndroidDriver driver;
    static UiAutomator2Options options;
    static SettingPage settingElement;
    @BeforeAll
    public static void setUp() throws MalformedURLException {
         options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setPlatformVersion("16");
        options.setDeviceName("emulator-5554");
        options.setAutomationName("UiAutomator2");
        options.setAppPackage("com.android.settings");
        options.setAppActivity("com.android.settings.Settings");
        options.setNoReset(true);
        options.setNewCommandTimeout(Duration.ofSeconds(150));
    }

    @BeforeEach
    public void startAppSession() throws MalformedURLException {
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
        settingElement=new SettingPage(driver);
    }

    @Test
    public void testSettings() {
        settingElement.scroll();
        Assertions.assertTrue(settingElement.getTitle());
    }

    @AfterEach
    public void stopAppSession() {
        if (driver != null) {
            driver.quit();
        }
    }

}
