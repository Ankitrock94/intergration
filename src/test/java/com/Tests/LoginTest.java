package com.Tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.Base.BaseTest;
import com.Pages.LoginPages;

@Test
public class LoginTest extends BaseTest  {
	
	
	 public void testLogin() {
	
	driver.get("https://saucedemo.com/");
	
    LoginPages login = new LoginPages(driver);

			
	driver.findElement(By.name("user-name")).sendKeys("standard_user");
	
	driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
	
	driver.findElement(By.id("login-button")).click();
	
	
    System.out.println("Login Test Executed");

	 }

}
