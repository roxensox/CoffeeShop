import { CurrencyPipe } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';

interface Beverage {
  id: number | null;
  name: string;
  price: number;
}

interface Ingredient {
  id: number | null;
  name: string;
  calories: number;
  grams: number;
  allergens: string[];
}

interface BeverageListResponse {
  status: string;
  beverages: Beverage[];
}

interface IngredientListResponse {
  status: string;
  ingredients: Ingredient[];
}

interface CreateBeverageResponse {
  status: string;
  beverage: Beverage;
}

interface CreateIngredientResponse {
  status: string;
  ingredient: Ingredient;
}

@Component({
  selector: 'app-root',
  imports: [CurrencyPipe, ReactiveFormsModule],
  templateUrl: './app.html',
  styleUrl: './app.scss',
})
export class App implements OnInit {
  private readonly http = inject(HttpClient);
  private readonly formBuilder = inject(FormBuilder);

  protected readonly activeSection = signal<'beverages' | 'ingredients'>('beverages');
  protected readonly beverages = signal<Beverage[]>([]);
  protected readonly ingredients = signal<Ingredient[]>([]);
  protected readonly errorMessage = signal('');
  protected readonly successMessage = signal('');
  protected readonly isLoading = signal(false);
  protected readonly isSaving = signal(false);

  protected readonly beverageForm = this.formBuilder.nonNullable.group({
    name: ['', [Validators.required, Validators.maxLength(50)]],
    basePriceCents: [0, [Validators.required, Validators.min(0), Validators.max(99999)]],
  });

  protected readonly ingredientForm = this.formBuilder.nonNullable.group({
    name: ['', [Validators.required, Validators.maxLength(80)]],
    cals: [0, [Validators.required, Validators.min(0), Validators.max(100)]],
    grams: [1, [Validators.required, Validators.min(0), Validators.max(500)]],
  });

  ngOnInit(): void {
    this.loadBeverages();
    this.loadIngredients();
  }

  protected showSection(section: 'beverages' | 'ingredients'): void {
    this.activeSection.set(section);
    this.errorMessage.set('');
    this.successMessage.set('');
  }

  protected loadBeverages(): void {
    this.isLoading.set(true);
    this.errorMessage.set('');

    this.http.get<BeverageListResponse>('/api/beverages').subscribe({
      next: (response) => {
        this.beverages.set(response.beverages ?? []);
        this.isLoading.set(false);
      },
      error: () => {
        this.errorMessage.set('Could not load beverages. Make sure Spring Boot is running on port 8080.');
        this.isLoading.set(false);
      },
    });
  }

  protected loadIngredients(): void {
    this.isLoading.set(true);
    this.errorMessage.set('');

    this.http.get<IngredientListResponse>('/api/ingredients').subscribe({
      next: (response) => {
        this.ingredients.set(response.ingredients ?? []);
        this.isLoading.set(false);
      },
      error: () => {
        this.errorMessage.set('Could not load ingredients. Make sure Spring Boot is running on port 8080.');
        this.isLoading.set(false);
      },
    });
  }

  protected createBeverage(): void {
    if (this.beverageForm.invalid) {
      this.beverageForm.markAllAsTouched();
      return;
    }

    this.isSaving.set(true);
    this.errorMessage.set('');
    this.successMessage.set('');

    this.http.post<CreateBeverageResponse>('/api/beverages', this.beverageForm.getRawValue()).subscribe({
      next: (response) => {
        this.beverages.update((beverages) => [...beverages, response.beverage]);
        this.successMessage.set(`${response.beverage.name} was added.`);
        this.beverageForm.reset({ name: '', basePriceCents: 0 });
        this.isSaving.set(false);
      },
      error: () => {
        this.errorMessage.set('Could not create that beverage. Check the request shape and backend logs.');
        this.isSaving.set(false);
      },
    });
  }

  protected createIngredient(): void {
    if (this.ingredientForm.invalid) {
      this.ingredientForm.markAllAsTouched();
      return;
    }

    this.isSaving.set(true);
    this.errorMessage.set('');
    this.successMessage.set('');

    this.http.post<CreateIngredientResponse>('/api/ingredients', this.ingredientForm.getRawValue()).subscribe({
      next: (response) => {
        this.ingredients.update((ingredients) => [...ingredients, response.ingredient]);
        this.successMessage.set(`${response.ingredient.name} was added.`);
        this.ingredientForm.reset({ name: '', cals: 0, grams: 1 });
        this.isSaving.set(false);
      },
      error: () => {
        this.errorMessage.set('Could not create that ingredient. Check the request shape and backend logs.');
        this.isSaving.set(false);
      },
    });
  }
}
