package com.smartcare.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.smartcare.dataprovider.ConfigReader;
import com.smartcare.factory.BrowserFactory;

public class Sample {

	public static void main (String[] args) {
		
	
		System.out.println("I am launching the browser");
		
		WebDriver driver =  BrowserFactory.startBrowser(ConfigReader.practiceConfigProperty("Browser"),ConfigReader.practiceConfigProperty("appURL"));
		 
		 System.out.println("Working on the Browser");
		 
		// driver.findElement(By.xpath("//input[@id='email1']")).sendKeys("admin@email.com");
		// driver.findElement(By.xpath("//input[@id='password1']")).sendKeys("admin@123");
		 //driver.findElement(By.xpath("//button[@type='submit']")).click();
		 
		 driver.findElement(By.xpath("//a[normalize-space()='New user? Signup']")).click();
		 
		 
		 
	}
	
}
