package com.modernwellness.beverage;

import com.modernwellness.beverage.dto.BeverageResponse;
import com.modernwellness.beverage.dto.CreateBeverageRequest;
import com.modernwellness.beverage.dto.EditBeverageResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/beverages")
public class BeverageController {
	private final BeverageService beverageService;

	public BeverageController(BeverageService beverageService) {
		this.beverageService = beverageService;
	}

	@GetMapping
	public BeverageResponse getBeverages() {
		return new BeverageResponse("ok", beverageService.getBeverages());
	}

	@PostMapping
	public EditBeverageResponse addBeverage(@RequestBody CreateBeverageRequest request) {
		Beverage beverage = beverageService.createBeverage(request);
		return new EditBeverageResponse("ok", beverage);
	}
}
