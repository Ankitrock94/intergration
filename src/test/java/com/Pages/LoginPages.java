package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPages {
	
	 WebDriver driver;

	    By username = By.name("user-name");
	    By password = By.xpath(("//input[@id='password']"));
	    By loginBtn = By.id("login-button");

	    public LoginPages(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void login(String user, String pass) {
	        driver.findElement(username).sendKeys(user);
	        driver.findElement(password).sendKeys(pass);
	        driver.findElement(loginBtn).click();
	    }

}
