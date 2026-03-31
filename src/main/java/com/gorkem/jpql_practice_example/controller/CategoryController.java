package com.gorkem.jpql_practice_example.controller;

import com.gorkem.jpql_practice_example.dto.response.CategoryResponseDTO;
import com.gorkem.jpql_practice_example.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategories() {
        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategoriesByRestaurant(@PathVariable Long restaurantId) {
        return ResponseEntity.ok(categoryService.getAllCategoriesByRestaurant(restaurantId));
    }

    @GetMapping("/drinks")
    public ResponseEntity<List<CategoryResponseDTO>> getByNameDrinks() {
        return ResponseEntity.ok(categoryService.getByNameDrinks());
    }

    @GetMapping("/sorted")
    public ResponseEntity<List<CategoryResponseDTO>> getOrderAllCategoriesNamesDescending() {
        return ResponseEntity.ok(categoryService.getOrderAllCategoriesNamesDescending());
    }
}