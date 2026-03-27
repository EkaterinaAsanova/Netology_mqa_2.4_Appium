package ru.netology;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.net.MalformedURLException;
import java.net.URL;
import static io.appium.java_client.remote.IOSMobileCapabilityType.BUNDLE_ID;
import static io.appium.java_client.remote.MobileCapabilityType.AUTOMATION_NAME;
import static io.appium.java_client.remote.MobileCapabilityType.DEVICE_NAME;
import static org.openqa.selenium.remote.CapabilityType.PLATFORM_NAME;

public class ChangeTextTest_Appium {
    enum Platform {
        Android,
        IOS
    };
    Platform platform = Platform.Android;

    private AppiumDriver driver;
    private MobileObjects mobileObjects;

    private URL getUrl() {
        try {
            return new URL("http://127.0.0.1:4723");
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @BeforeEach
    public void createDriver() {
        DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
        if (platform == Platform.Android) {
            desiredCapabilities.setCapability("appium:platformName", "android");
            desiredCapabilities.setCapability("appium:deviceName", "Asanova");
            desiredCapabilities.setCapability("appium:appPackage", "ru.netology.testing.uiautomator");
            desiredCapabilities.setCapability("appium:appActivity", "ru.netology.testing.uiautomator.MainActivity");
            desiredCapabilities.setCapability("appium:automationName", "uiautomator2");
            driver = new AndroidDriver(getUrl(), desiredCapabilities);
        } else if (platform == Platform.IOS) {
            desiredCapabilities.setCapability(PLATFORM_NAME, "iOS");
            desiredCapabilities.setCapability(DEVICE_NAME, "iPhone 11");
            desiredCapabilities.setCapability(BUNDLE_ID, "com.shubham-iosdev.Calculator-UI");
            desiredCapabilities.setCapability(AUTOMATION_NAME, "XCUITest");
            driver = new IOSDriver(getUrl(), desiredCapabilities);
        }
        mobileObjects = new MobileObjects(driver);
    }

    @Test
    void TestEmptyText() {
        mobileObjects.inputField.isDisplayed();
        mobileObjects.inputField.click();
        mobileObjects.inputField.sendKeys(" ");

        mobileObjects.buttonChange.isDisplayed();
        mobileObjects.buttonChange.click();

        mobileObjects.textChanged.isDisplayed();

        Assertions.assertEquals("Hello UiAutomator!", mobileObjects.textChanged.getText());
    }
    @Test
    void TestTextOpenInNewActivity() {
        mobileObjects.inputField.isDisplayed();
        mobileObjects.inputField.click();
        mobileObjects.inputField.sendKeys("Asanova Ekaterina");

        mobileObjects.buttonActivity.isDisplayed();
        mobileObjects.buttonActivity.click();

        By textLocator = By.id(mobileObjects.activityText.getAttribute("resource-id"));
        new WebDriverWait(driver, 10)
                .until(ExpectedConditions.visibilityOfElementLocated(textLocator));

        Assertions.assertEquals("Asanova Ekaterina", mobileObjects.activityText.getText());

    }
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

}