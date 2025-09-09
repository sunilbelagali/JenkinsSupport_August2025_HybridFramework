package com.smartcare.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import net.bytebuddy.asm.Advice.This;

public class LoginPage 

{
	WebDriver driver;
	public LoginPage(WebDriver driver)
	{
		// TODO Auto-generated constructor stub
		this.driver = driver;
		
	}
	
	private By usernameLoc = By.xpath("//input[@id='email1']");
	private By passwordLoc = By.xpath("//input[@id='password1']");
	private By siginButtonLoc = By.xpath("//button[@type='submit']");
	
	public HomePage loginToApplication(String username, String password)
	{
		driver.findElement(usernameLoc).sendKeys(username);
		driver.findElement(passwordLoc).sendKeys(password);
		driver.findElement(siginButtonLoc).click();
		
		HomePage home = new HomePage(driver);
		return home;
	}
}
