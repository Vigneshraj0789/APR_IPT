package com.testng;

import org.testng.annotations.Test;

import com.base.Base_Class;

public class InvocationCountClass extends Base_Class {

	@Test(invocationCount = 5)
	private void testMethod() {

		launchBrowser("chrome");
		launchUrl("https://www.google.com/");
		browserTermination();
	}
	@Test
	private void sampleTest() {
		System.out.println("Sample Test");
		
	}
}
