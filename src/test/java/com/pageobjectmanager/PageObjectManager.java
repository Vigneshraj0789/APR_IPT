package com.pageobjectmanager;

import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.SearchPage;
import com.utility.FileReaderManager;

public class PageObjectManager {
	private LoginPage loginPage;
	private FileReaderManager fileReader;
	private SearchPage searchPage;
	
	public LoginPage getLoginPage() {
		if (loginPage == null) {
			loginPage = new LoginPage();
		}
		return loginPage;
	}
	public SearchPage getSearchPage() {
		if (searchPage == null) {
			searchPage = new SearchPage();
		}
		return searchPage;
	}
	public FileReaderManager getFileReader() {
		if (fileReader == null) {
			fileReader = new FileReaderManager();
		}
		return fileReader;
	}
}
