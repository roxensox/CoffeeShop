package com.modernwellness.beverage;

import com.modernwellness.beverage.dto.CreateBeverageRequest;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BeverageService {
	private final BeverageRepository beverageRepository;

	public BeverageService(BeverageRepository beverageRepository) {
		this.beverageRepository = beverageRepository;
	}

	public Beverage createBeverage(CreateBeverageRequest request) {
		Beverage beverage = new Beverage(request.cleanName(), request.cleanPrice());
		if (beverage.getPrice() > 0 && !(beverage.getName().isEmpty())) {
			return beverageRepository.save(beverage);
		}
		return new Beverage("Failed to save", -1);
	}

	public List<Beverage> getBeverages() {
		return beverageRepository.findAll();
	}
}
