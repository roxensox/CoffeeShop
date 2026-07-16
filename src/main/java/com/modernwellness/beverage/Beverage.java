package com.modernwellness.beverage;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Beverage {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;

	public Long getId() {
		return this.id;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		if (name.length() <= 50) {
			this.name = name;
		} else {
			this.name = "";
		}
	}

	public Beverage(String name) {
		this.id = -1L;
		this.setName(name);
	}

	public Beverage() {
		this.id = -1L;
		this.name = "";
	}
}
