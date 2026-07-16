package com.modernwellness.beverage.dto;

public record CreateBeverageRequest(String name, int basePriceCents) {
	public String cleanName() {
		String cleanName = name.trim();
		if (cleanName.length() < 50 && cleanName.length() > 0) {
			return cleanName;
		}
		return "";
	}

	public int cleanPrice() {
		if (basePriceCents >= 0 && basePriceCents < 100000) {
			return basePriceCents();
		}
		return -1;
	}
}
