package com.coffeeshop.beverage.dto;

import com.coffeeshop.beverage.Beverage;

import java.util.List;

public record BeverageResponse(String status, List<Beverage> beverages) {
}
