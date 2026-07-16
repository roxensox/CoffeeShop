package com.modernwellness.ingredient.dto;

import com.modernwellness.ingredient.Ingredient;

public record CreateIngredientResponse(String status, Ingredient ingredient) {
}
