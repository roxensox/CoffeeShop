package com.modernwellness.beverage;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToMany;
import java.util.List;
import java.util.ArrayList;

import com.modernwellness.ingredient.Ingredient;

@Entity
public class Beverage {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private int priceCents;

	// Nutrition data will be derived from this list
	@ManyToMany
	List<Ingredient> ingredients;

	public Long getId() {
		return this.id;
	}

	public String getName() {
		return this.name;
	}

	public int getPrice() {
		return this.priceCents;
	}

	public void setName(String name) {
		if (name.length() <= 50) {
			this.name = name;
		} else {
			this.name = "";
		}
	}

	public Beverage(String name, int priceCents) {
		this.setName(name);
		this.priceCents = priceCents;
		this.ingredients = new ArrayList<>();
	}

	// Included because JPA requires a no-argument constructor
	protected Beverage() {
		this.ingredients = new ArrayList<>();
	}
}
