package com.modernwellness.beverage.dto;

import com.modernwellness.beverage.Beverage;

public record EditBeverageResponse(String status, Beverage beverage) {
}
