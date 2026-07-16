package com.modernwellness.ingredient;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.List;
import java.util.ArrayList;

class IngredientTests {
	String testName = "TestStuff";
	int testCals = 50;
	int testGrams = 2;

	@Test
	public void testConstructorEmpty() {
		Ingredient testIngredient = new Ingredient();
		List<String> testAllergens = new ArrayList<>();
		assertEquals(testIngredient.getName(), "");
		assertEquals(testIngredient.getId(), null);
		assertEquals(testIngredient.getCalories(), 0);
		assertEquals(testIngredient.getGrams(), 1);
		assertEquals(testIngredient.getAllergens(), testAllergens);
	}

	@Test
	public void testConstructorFull() {
		Ingredient testIngredient = new Ingredient(this.testName, this.testCals, this.testGrams);
		List<String> testAllergens = new ArrayList<>();
		assertEquals(testIngredient.getName(), this.testName);
		assertEquals(testIngredient.getId(), null);
		assertEquals(testIngredient.getCalories(), this.testCals);
		assertEquals(testIngredient.getGrams(), this.testGrams);
		assertEquals(testIngredient.getAllergens(), testAllergens);
	}

	@Test
	public void testAddAllergen() {
		List<String> testList = new ArrayList<>();
		testList.add("Wheat");
		Ingredient testIngredient = new Ingredient(this.testName, this.testCals, this.testGrams);
		testIngredient.addAllergen("Wheat");
		assertEquals(testIngredient.getAllergens(), testList);
	}
}
