package com.example.food.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class FoodRecommendationService {

    private final FoodService recommendedFoodService;

    @Autowired
    public FoodRecommendationService(
            @Qualifier("nonVegFoodService") @Lazy FoodService recommendedFoodService) {
        this.recommendedFoodService = recommendedFoodService;
    }

    public Map<String, Object> getRecommendation() {
        Map<String, Object> response = new LinkedHashMap<>(recommendedFoodService.getFoodDetails());
        response.put("recommendationNote", "Chef's Special Recommendation");
        return response;
    }
}
