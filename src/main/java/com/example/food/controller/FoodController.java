package com.example.food.controller;

import com.example.food.service.FoodRecommendationService;
import com.example.food.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/food")
public class FoodController {

    private final FoodService defaultFoodService;
    private final FoodService vegFoodService;
    private final FoodService nonVegFoodService;
    private final FoodRecommendationService recommendationService;

    @Autowired
    public FoodController(
            FoodService defaultFoodService,
            @Qualifier("vegFoodService") FoodService vegFoodService,
            @Qualifier("nonVegFoodService") @Lazy FoodService nonVegFoodService,
            FoodRecommendationService recommendationService) {
        this.defaultFoodService = defaultFoodService;
        this.vegFoodService = vegFoodService;
        this.nonVegFoodService = nonVegFoodService;
        this.recommendationService = recommendationService;
    }

    @GetMapping("/default")
    public Map<String, Object> getDefaultFood() {
        return defaultFoodService.getFoodDetails();
    }

    @GetMapping("/veg")
    public Map<String, Object> getVegFood() {
        return vegFoodService.getFoodDetails();
    }

    @GetMapping("/nonveg")
    public Map<String, Object> getNonVegFood() {
        return nonVegFoodService.getFoodDetails();
    }

    @GetMapping("/recommendation")
    public Map<String, Object> getRecommendedFood() {
        return recommendationService.getRecommendation();
    }
}
