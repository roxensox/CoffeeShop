package com.modernwellness.ingredient;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Ingredient {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;
	private int calories;
	private int grams;

	@ElementCollection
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

	// Constructors
	public Ingredient() {
		this.name = "";
		this.calories = 0;
		this.grams = 1;
		this.allergens = new ArrayList<>();
	}

	public Ingredient(String name, int calories, int grams) {
		this.name = name;
		this.calories = calories;
		this.grams = grams;
		this.allergens = new ArrayList<>();
	}
}
