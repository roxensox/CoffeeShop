package com.coffeeshop.beverage.dto;

import com.coffeeshop.beverage.Beverage;

public record EditBeverageResponse(String status, Beverage beverage) {
}
