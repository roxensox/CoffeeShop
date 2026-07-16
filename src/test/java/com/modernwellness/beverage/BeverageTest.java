package com.modernwellness.beverage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class BeverageTests {
	@Test
	public void testConstructorValidInput() {
		String name = "Oatmeal Drank";
		Beverage testBev = new Beverage(name);
		assertEquals(name, testBev.getName());
		assertEquals(-1L, testBev.getId());
	}

	@Test
	public void testSetNameValid() {
		Beverage testBev = new Beverage();
		assertEquals("", testBev.getName());
		testBev.setName("Latte");
		assertEquals("Latte", testBev.getName());
	}

	@Test
	public void testSetNameInvalid() {
		Beverage testBev = new Beverage(
				"Hello there, General Kenobi. You're a pretty big guy... for you. Have you heard about the tragedy of darth pl...");
		assertEquals(testBev.getName(), "");
		assertEquals(testBev.getId(), -1L);
		testBev.setName("0123456789012345678901234567890123456789012345678901234567890");
		assertNotEquals("0123456789012345678901234567890123456789012345678901234567890", testBev.getName());
	}
}
