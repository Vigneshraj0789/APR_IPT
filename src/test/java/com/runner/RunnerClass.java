package com.runner;

import java.awt.AWTException;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.base.Base_Class;

public class RunnerClass extends Base_Class {

	public static void main(String[] args) throws AWTException {
		launchBrowser("chrome");
		launchUrl("https://www.google.com/");
		WebElement element = driver.findElement(By.name("q"));
		passInput(element, "Rose");
		keypress(KeyEvent.VK_ENTER);
//		windowsHandling(0);
//		selectOptions(element, "index", "0");
//		implicitWait("sec", 30);
		
	}

}
