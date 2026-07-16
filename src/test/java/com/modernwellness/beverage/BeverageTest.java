package com.modernwellness.beverage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class BeverageTests {
	private int testPrice = 0;
	private String testName = "Oatmeal Drank";

	@Test
	public void testConstructorValidInput() {
		Beverage testBev = new Beverage(testName, testPrice);
		assertEquals(testName, testBev.getName());
		assertEquals(testBev.getId(), null);
	}

	@Test
	public void testSetNameValid() {
		Beverage testBev = new Beverage(testName, testPrice);
		assertEquals(testName, testBev.getName());
		testBev.setName("Latte");
		assertEquals("Latte", testBev.getName());
	}

	@Test
	public void testSetNameInvalid() {
		Beverage testBev = new Beverage(
				"Hello there, General Kenobi. You're a pretty big guy... for you. Have you heard about the tragedy of darth pl...",
				testPrice);
		assertEquals(testBev.getName(), "");
		assertEquals(testBev.getId(), null);
		testBev.setName("0123456789012345678901234567890123456789012345678901234567890");
		assertNotEquals("0123456789012345678901234567890123456789012345678901234567890", testBev.getName());
	}
}
