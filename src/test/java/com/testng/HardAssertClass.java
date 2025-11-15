package com.testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertClass {
	
	@Test
	private void demo() {
		String act = "Yuvaraj";
		String exp = "Yuvaraj";
		
		Assert.assertEquals(act, exp);
		
		System.out.println("Validation");

}
}