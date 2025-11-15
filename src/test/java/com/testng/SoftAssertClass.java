package com.testng;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertClass {

	@Test
	private void demo() {
		String act = "Yuvaraj";
		String exp = "Yuvaraj12";
		
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(act, exp);
		System.out.println("Verification");

	}
}
