package com.coffeeshop.ingredient.dto;

import com.coffeeshop.ingredient.Ingredient;

public record CreateIngredientResponse(String status, Ingredient ingredient) {
}
