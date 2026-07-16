package com.modernwellness.ingredient;

import com.modernwellness.ingredient.dto.CreateIngredientRequest;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class IngredientService {
	private final IngredientRepository ingredientRepository;

	public IngredientService(IngredientRepository ingredientRepository) {
		this.ingredientRepository = ingredientRepository;
	}

	public Ingredient createIngredient(CreateIngredientRequest request) {
		Ingredient ingredient = new Ingredient(request.cleanName(), request.cleanCals(), request.cleanGrams());
		if (!(ingredient.getName().equals("INVALID") || ingredient.getCalories() < 0
				|| ingredient.getGrams() < 0)) {
			return ingredientRepository.save(ingredient);
		}
		return new Ingredient("INVALID", -1, -1);
	}

	public List<Ingredient> getIngredients() {
		return ingredientRepository.findAll();
	}
}
