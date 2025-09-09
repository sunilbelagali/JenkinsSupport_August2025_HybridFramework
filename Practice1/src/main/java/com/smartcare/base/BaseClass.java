package com.smartcare.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.smartcare.dataprovider.ConfigReader;
import com.smartcare.factory.BrowserFactory;

public class BaseClass 

{
	public WebDriver driver;
	@BeforeClass
	public void setup() 
	{
		driver = BrowserFactory.startBrowser(ConfigReader.practiceConfigProperty("Browser"), 
				ConfigReader.practiceConfigProperty("appURL"));
	}
	
	@AfterClass
	public void teardown()
	{
		BrowserFactory.closeAllSession();
	}
	
}
