package com.testng;

import org.testng.annotations.Test;

public class DependsOnMethods {
	@Test(priority = 1)
	private void sampleOne() {
	System.out.println("SAMPLE ONE");
	}
	@Test(priority = 2)
	private void sampleTwo() {
	System.out.println("SAMPLE TWO");
	}
	@Test(dependsOnMethods = {"sampleOne","sampleTwo"})
	private void sampleThree() {
	System.out.println("SAMPLE Three");
	}

}
