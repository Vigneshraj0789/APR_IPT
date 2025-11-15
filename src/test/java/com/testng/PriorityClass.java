package com.testng;

import org.testng.annotations.Test;

public class PriorityClass {
	@Test(priority = -5)
	private void login() {
		System.out.println("LOGIN");
	}
	@Test(priority = -3)
	private void search() {
		System.out.println("SEARCH");
	}
	@Test(priority = 1)
	private void addToCart() {
		System.out.println("ADDTOCART");
	}
	@Test(priority = 5)
	private void placeOrder() {
		System.out.println("PLACEORDER");
	}
}
