package com.testng;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.base.Base_Class;

public class ExcelDataProvider extends Base_Class {

	@DataProvider(name = "excelDataProvider")
	public Object[][] dataProviderMethod() {
		String filePath = System.getProperty("user.dir") + "\\src\\test\\resources\\TestData.xlsx";
		String sheetName = "data";
		return ExcelReader.getExcelData(filePath, sheetName);
		}
	
	@Test(dataProvider = "excelDataProvider" )
	private void login(String username, String password) {
	launchBrowser("chrome");
	launchUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	implicitWait("sec", 30);
	driver.findElement(By.name("username")).sendKeys(username);
	driver.findElement(By.name("password")).sendKeys(password);
	driver.findElement(By.xpath("//button[@type='submit']")).submit();

	System.out.println("UserName : " + username + "| Paasword :" + password);
	}
}
