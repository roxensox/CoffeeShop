package com.modernwellness.ingredient.dto;

public record CreateIngredientRequest(String name, int cals, int grams) {
	public String cleanName() {
		if (name().trim().isEmpty()) {
			return "INVALID";
		}
		return name().trim();
	}

	public int cleanCals() {
		if (cals() < 0 || cals() > 100) {
			return -1;
		}
		return cals();
	}

	public int cleanGrams() {
		if (grams() < 0 || grams() > 500) {
			return -1;
		}
		return grams();
	}
}
