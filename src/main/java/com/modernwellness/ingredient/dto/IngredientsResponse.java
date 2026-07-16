package com.modernwellness.ingredient.dto;

import java.util.List;
import com.modernwellness.ingredient.Ingredient;

public record IngredientsResponse(String status, List<Ingredient> ingredients) {
}
