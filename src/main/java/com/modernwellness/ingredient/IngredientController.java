package com.modernwellness.ingredient;

import com.modernwellness.ingredient.dto.CreateIngredientRequest;
import com.modernwellness.ingredient.dto.CreateIngredientResponse;
import com.modernwellness.ingredient.dto.IngredientsResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/ingredients")
public class IngredientController {
	private final IngredientService ingredientService;

	public IngredientController(IngredientService ingredientService) {
		this.ingredientService = ingredientService;
	}

	@GetMapping
	public IngredientsResponse getIngredients() {
		return new IngredientsResponse("ok", ingredientService.getIngredients());
	}

	@PostMapping
	public CreateIngredientResponse addIngredient(@RequestBody CreateIngredientRequest request) {
		Ingredient ingredient = ingredientService.createIngredient(request);
		return new CreateIngredientResponse("ok", ingredient);
	}
}
