package com.testng;

import org.openqa.selenium.By;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.base.Base_Class;

public class ParameterizationClass extends Base_Class {
	
	@Test
	@Parameters({"username","password"})
	private void login(String username, String password) {
	launchBrowser("chrome");
	launchUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	implicitWait("sec", 30);
	driver.findElement(By.name("username")).sendKeys(username);
	driver.findElement(By.name("password")).sendKeys(password);
	driver.findElement(By.xpath("//button[@type='submit']")).submit();

	}
}
