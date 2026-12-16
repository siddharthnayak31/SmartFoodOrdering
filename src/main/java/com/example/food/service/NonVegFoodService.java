package com.example.food.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component("nonVegFoodService")
@Lazy
public class NonVegFoodService implements FoodService {

    public NonVegFoodService() {
        System.out.println("NonVegFoodService bean initialized (Lazy - @Lazy)");
    }

    @Override
    public Map<String, Object> getFoodDetails() {
        Map<String, Object> details = new LinkedHashMap<>();
        details.put("foodType", "Non-Vegetarian");
        details.put("foodName", "Butter Chicken");
        details.put("price", 320);
        details.put("availability", "Available");
        return details;
    }
}
