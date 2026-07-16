package com.modernwellness.ingredient;

import java.util.ArrayList;
import java.util.List;

public class Ingredient {
	private Long id;
	private String name;
	private int calories;
	private int grams;
	private List<String> allergens;

	public Long getId() {
		return this.id;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getCalories() {
		return this.calories;
	}

	public void setCalories(int calories) {
		this.calories = calories;
	}

	public int getGrams() {
		return this.grams;
	}

	public void setGrams(int grams) {
		this.grams = grams;
	}

	public Boolean addAllergen(String allergen) {
		return this.allergens.add(allergen);
	}

	public Boolean removeAllergen(String allergen) {
		for (int i = 0; i < this.allergens.size(); i++) {
			String curr = this.allergens.get(i);
			if (curr.equals(allergen)) {
				this.allergens.remove(i);
				return true;
			}
		}
		return false;
	}

	public List<String> getAllergens() {
		return this.allergens;
	}

	public Ingredient() {
		this.id = -1L;
		this.name = "";
		this.calories = 0;
		this.grams = 1;
		this.allergens = new ArrayList<>();
	}
}
