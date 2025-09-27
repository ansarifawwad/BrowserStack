package com.browserStack;

import java.net.URL;
import java.util.HashMap;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.net.Urls;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.BeforeTest;
import org.testng.Assert;
import org.testng.annotations.*;

public class BaseTest {
	public WebDriver driver;
	
	@BeforeTest
	public void beforeTest() throws Exception{
		MutableCapabilities capabilities = new MutableCapabilities();
		HashMap<String, Object> bstackOptions = new HashMap<String, Object>();
		capabilities.setCapability("browserName", "Chrome");
		bstackOptions.put("os", "Windows");
		bstackOptions.put("osVersion", "10");
		bstackOptions.put("browserVersion", "120.0");
		bstackOptions.put("userName", "fawwadansari_RUSBJ7");
		bstackOptions.put("accessKey", "U4y8HNuVfWK7EVDZk5Qc");
		bstackOptions.put("consoleLogs", "info");
		bstackOptions.put("buildName", "Test Build");      // Build name
//        bstackOptions.put("sessionName", "Google Search Test"); // Session name
        bstackOptions.put("consoleLogs", "info");
		capabilities.setCapability("bstack:options", bstackOptions);
		driver = new RemoteWebDriver(new URL("https://hub.browserstack.com/wd/hub"),capabilities );

	}
	
	@Test
	public void test() {
		driver.get("https://www.testathon.live");
        driver.manage().window().maximize();
        String expectedTitle = "StackDemo";
        Assert.assertEquals(driver.getTitle(), expectedTitle, "Page title does not match!");
        
	}
	
	@AfterTest
	public void teardown() {
		driver.quit();
	}

}
