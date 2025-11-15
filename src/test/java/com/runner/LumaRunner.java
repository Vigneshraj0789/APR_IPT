package com.runner;

import java.io.IOException;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;

public class LumaRunner extends Base_Class {

	public static void main(String[] args) throws IOException, InterruptedException {

		PageObjectManager pageObjectManager = new PageObjectManager();
		launchBrowser(pageObjectManager.getFileReader().getDataProperty("browser"));
		launchUrl(pageObjectManager.getFileReader().getDataProperty("url"));
		pageObjectManager.getLoginPage().validLogin();
		pageObjectManager.getSearchPage().searchProduct();
		

	}
}
