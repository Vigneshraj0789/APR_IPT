package com.testng;

import org.testng.annotations.Test;

public class GroupsClass {
	@Test(groups = "VEG")
	private void dosai() {
		System.out.println("DOSAI");
	}

	@Test(groups = "VEG")
	private void poori() {
		System.out.println("POORI");
	}

	@Test(groups = "VEG")
	private void idlly() {
		System.out.println("IDLLY");
	}

	@Test(groups = "NONVEG")
	private void chickenBriyani() {
		System.out.println("CHICKENBRIYANI");
	}

	@Test(groups = "NONVEG")
	private void fisFry() {
		System.out.println("FISHFRY");
	}

	@Test(groups = "NONVEG")
	private void mutton() {
		System.out.println("MUTTON");
	}

	@Test(groups = "EC")
	private void watch() {
		System.out.println("WATCH");
	}

	@Test(groups = "EC")
	private void lapTop() {
		System.out.println("LAPTOP");
	}

	@Test(groups = "EC")
	private void mobile() {
		System.out.println("MOBILE");
	}

}
