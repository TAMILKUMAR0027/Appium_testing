package tests;

import java.net.URL;

import org.openqa.selenium.By;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class DialerTest {

	public static void main(String[] args) throws Exception {

		UiAutomator2Options options = new UiAutomator2Options();

		options.setCapability("platformName", "Android");
		options.setCapability("automationName", "UiAutomator2");
		options.setCapability("deviceName", "Android");
		options.setCapability("udid", "10MFABF8XT000AA");

		AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

		Thread.sleep(3000);
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc='Phone']")).click();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.LinearLayout[contains(@content-desc,'6-')]")).click();
		driver.findElement(By.xpath("//android.widget.LinearLayout[contains(@content-desc,'3-')]")).click();
		driver.findElement(By.xpath("//android.widget.LinearLayout[contains(@content-desc,'8-')]")).click();
		driver.findElement(By.xpath("//android.widget.LinearLayout[contains(@content-desc,'1-')]")).click();
		driver.findElement(
				By.xpath("//android.widget.GridView/android.widget.LinearLayout[11]/android.widget.TextView[1]"))
				.click();
		driver.findElement(By.xpath("//android.widget.LinearLayout[contains(@content-desc,'6-')]")).click();
		driver.findElement(By.xpath("//android.widget.LinearLayout[contains(@content-desc,'7-')]")).click();
		driver.findElement(By.xpath("//android.widget.LinearLayout[contains(@content-desc,'5-')]")).click();
		driver.findElement(
				By.xpath("//android.widget.GridView/android.widget.LinearLayout[11]/android.widget.TextView[1]"))
				.click();
		driver.findElement(By.xpath("//android.widget.LinearLayout[contains(@content-desc,'6-')]")).click();

		Thread.sleep(1000);
		driver.findElement(By.xpath("//android.widget.Button[@content-desc='Dial']")).click();

		System.out.println("Call initiated successfully");

		Thread.sleep(5000);

		driver.quit();
	}
}