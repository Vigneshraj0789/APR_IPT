package com.base;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public abstract class Base_Class {

	public static WebDriver driver;

	protected static WebDriver launchBrowser(String browserName) {
		try {
			if (browserName.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			} else if (browserName.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			} else if (browserName.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING BROWSER LAUNCH");
		}
		driver.manage().window().maximize();
		return driver;
	}

	protected static void launchUrl(String url) {
		try {
			driver.get(url);
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING URL LAUNCH");
		}
	}

	protected static void closeBrowser() {
		try {
			driver.close();
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING BROWSER CLOSING");
		}
	}

	protected static void browserTermination() {
		try {
			driver.quit();
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING BROWSER TERMINATION");
		}
	}

	protected static void passInput(WebElement element, String value) {
		try {
			element.sendKeys(value);
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING VALUE PASSING");
		}
	}

	protected static void clickOnElement(WebElement element) {
		try {
			element.click();
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING ELEMENT CLICK");
		}
	}

	protected static void windowsHandling(int num) {
		try {
			List<String> allWindow = new ArrayList(driver.getWindowHandles());
			driver.switchTo().window(allWindow.get(num));
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING WINDOWS HANDELING");
		}
	}

	protected static void selectOptions(WebElement element, String type, String value) {
		try {
			Select select = new Select(element);
			if (type.equalsIgnoreCase("text")) {
				select.selectByVisibleText(value);
			} else if (type.equalsIgnoreCase("index")) {
				select.selectByIndex(Integer.parseInt(value));
			} else if (type.equalsIgnoreCase("value")) {
				select.selectByValue(value);
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING VALUE SELECTION");
		}

	}

	protected static void deSelectOptions(WebElement element, String type, String value) {
		try {
			Select select = new Select(element);
			if (type.equalsIgnoreCase("text")) {
				select.deselectByVisibleText(value);
			} else if (type.equalsIgnoreCase("index")) {
				select.deselectByIndex(Integer.parseInt(value));
			} else if (type.equalsIgnoreCase("value")) {
				select.deselectByValue(value);
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING VALUE DESELECTION");
		}
	}

	protected static void implicitWait(String type, int num) {
		try {
			if (type.equalsIgnoreCase("sec")) {
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(num));
			}else if (type.equalsIgnoreCase("min")) {
				driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(num));
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING ELEMENT WAIT");		
		}
	}
	protected static void keypress(int keyCode) throws AWTException {
		Robot r = new Robot();
		r.keyPress(keyCode);
	}
	
	protected static void dynamicScreenshot() throws IOException {
		try {
			Date currentDate = new Date();
			System.out.println(currentDate);
			String dateFile = currentDate.toString().replace(" ", "_").replace(":", "_");
			File screenShot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(screenShot, new File(".//Screenshort//"+dateFile+".png"));
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING TACKING SCREENSHOT");
			}
	}
	
	
	protected static void validation(String actual, String excepected) {
		try {
			Assert.assertEquals(actual, excepected);
		} catch (Exception e) {

			Assert.fail("ERROR : OCCUR DURING VALIDATION");
		}
	}
}
