package com.example.food.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component("vegFoodService")
@Primary
public class VegFoodService implements FoodService {

    public VegFoodService() {
        System.out.println("VegFoodService bean initialized (Eager - @Primary)");
    }

    @Override
    public Map<String, Object> getFoodDetails() {
        Map<String, Object> details = new LinkedHashMap<>();
        details.put("foodType", "Vegetarian");
        details.put("foodName", "Paneer Butter Masala");
        details.put("price", 220);
        details.put("availability", "Available");
        return details;
    }
}
