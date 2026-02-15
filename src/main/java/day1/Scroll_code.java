package day1;



import org.openqa.selenium.By;

import java.net.*;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.android.options.UiAutomator2Options;

public class Scroll_code {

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
       driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector())."
        		+ "scrollIntoView(new UiSelector().text(\"Picker\"));"));

	}

}
