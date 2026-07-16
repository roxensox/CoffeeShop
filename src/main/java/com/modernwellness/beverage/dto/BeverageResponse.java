package com.modernwellness.beverage.dto;

import com.modernwellness.beverage.Beverage;

import java.util.List;

public record BeverageResponse(String status, List<Beverage> beverages) {
}
