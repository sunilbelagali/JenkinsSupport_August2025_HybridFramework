package com.smartcare.factory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserFactory {

	static WebDriver driver;
	
	public static void closeAllSession()
	{
		driver.quit();
	}
	
	public static void closeurrentSession()
	{
		driver.close();
	}
	
	public static WebDriver getDriver()
	{
		return driver;
	}
	
	public static WebDriver startBrowser(String Browser, String appURL)
	{
		if (Browser.equalsIgnoreCase("Chrome"))
		{
			driver = new ChromeDriver();
		}
		
		else if (Browser.equalsIgnoreCase("Edge"))
		{
			driver = new EdgeDriver();
		}
		else if (Browser.equalsIgnoreCase("FireFox")) 
		{
			driver = new FirefoxDriver();
			
		}
		else
		{
			System.out.println("Currently we are not supported " +Browser+ "Browser");
		}
		
		driver.get(appURL);
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
	}
	
}
