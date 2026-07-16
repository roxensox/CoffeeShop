package com.coffeeshop.ingredient.dto;

import java.util.List;
import com.coffeeshop.ingredient.Ingredient;

public record IngredientsResponse(String status, List<Ingredient> ingredients) {
}
