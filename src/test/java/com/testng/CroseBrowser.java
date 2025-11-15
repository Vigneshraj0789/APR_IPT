package com.testng;

import org.testng.annotations.Test;

import com.base.Base_Class;

public class CroseBrowser extends Base_Class {
	@Test
	private void chrome() {
		launchBrowser("chrome");
		launchUrl("https://www.google.com/");
		System.out.println("BROESER ID : " + Thread.currentThread().getId());
	}

	@Test
	private void firefox() {
		launchBrowser("firefox");
		launchUrl("https://www.google.com/");
		System.out.println("BROESER ID : " + Thread.currentThread().getId());
	}

	@Test
	private void edge() {
		launchBrowser("edge");
		launchUrl("https://www.google.com/");
		System.out.println("BROESER ID : " + Thread.currentThread().getId());

	}
}
