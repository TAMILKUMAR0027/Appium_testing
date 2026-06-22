package tests;

import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.WebElement;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class SimpleCalculatorTest {

    public static void main(String[] args) throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");

        options.setDeviceName("Android");
        options.setUdid("10MFABF8XT000AA");

        options.setAppPackage("com.vivo.calculator");
        options.setAppActivity("com.vivo.calculator.Calculator");

        AndroidDriver driver =
                new AndroidDriver(
                        new URL("http://127.0.0.1:4723"),
                        options);

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(10));

        Thread.sleep(3000);

        // 2 + 1 = 3

        WebElement two =
                driver.findElement(
                        AppiumBy.id("com.vivo.calculator:id/digit_2"));

        WebElement plus =
                driver.findElement(
                        AppiumBy.id("com.vivo.calculator:id/op_add"));

        WebElement one =
                driver.findElement(
                        AppiumBy.id("com.vivo.calculator:id/digit_1"));

        WebElement equal =
                driver.findElement(
                        AppiumBy.id("com.vivo.calculator:id/eq"));

        two.click();
        plus.click();
        one.click();
        equal.click();

        System.out.println("2 + 1 completed successfully");

        Thread.sleep(5000);

        driver.quit();
    }
}