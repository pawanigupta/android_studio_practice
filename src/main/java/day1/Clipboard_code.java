package day1;

import org.openqa.selenium.By;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import java.net.*;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.android.options.UiAutomator2Options;

public class Clipboard_code {

	public static void main(String[] args) throws InterruptedException, MalformedURLException{
		// TODO Auto-generated method stub
		AppiumDriverLocalService service = AppiumDriverLocalService.buildDefaultService();
		service.start();
        UiAutomator2Options opt=new UiAutomator2Options();
        opt.setDeviceName("Pixel9a");
		opt.setApp("C:\\Users\\Pawani.Gupta\\eclipse-workspace\\adroid_studio_practice\\src\\main\\java\\resources\\ApiDemos-debug.apk"
		); 
               
        AndroidDriver driver=new AndroidDriver(new URL("http://127.0.0.1:4723"),opt);
        Thread.sleep(2000);
        driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"Views\"]")).click();
        Thread.sleep(2000);
        driver.setClipboardText("acorn");
        Thread.sleep(5000);
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector())."
        		+ "scrollIntoView(new UiSelector().text(\"Search View\"));")).click();
       Thread.sleep(2000);
       driver.findElement(By.xpath(
       "//android.widget.TextView[@content-desc=\"Filter\"]")).click();
       Thread.sleep(2000);
       driver.findElement(By.xpath(
       "//android.widget.EditText[@resource-id=\"android:id/search_src_text\"]"))
       .sendKeys(driver.getClipboardText());
       Thread.sleep(2000);
      Thread.sleep(12000);

	}

}
