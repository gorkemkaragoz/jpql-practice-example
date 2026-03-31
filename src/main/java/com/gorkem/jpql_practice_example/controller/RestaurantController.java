package com.gorkem.jpql_practice_example.controller;

import com.gorkem.jpql_practice_example.dto.response.RestaurantResponseDTO;
import com.gorkem.jpql_practice_example.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService restaurantService;

    @GetMapping
    public ResponseEntity<List<RestaurantResponseDTO>> getAllRestaurants() {
        return ResponseEntity.ok(restaurantService.getAllRestaurants());
    }

    @GetMapping("/sorted")
    public ResponseEntity<List<RestaurantResponseDTO>> getOrderAllRestaurantNamesAscending() {
        return ResponseEntity.ok(restaurantService.getOrderAllRestaurantNamesAscending());
    }

    @GetMapping("/pizza")
    public ResponseEntity<List<RestaurantResponseDTO>> getByNamePizza() {
        return ResponseEntity.ok(restaurantService.getByNamePizza());
    }

    @GetMapping("/location")
    public ResponseEntity<List<RestaurantResponseDTO>> getByLocation(@RequestParam String location) {
        return ResponseEntity.ok(restaurantService.getByLocation(location));
    }

    @GetMapping("/pizza-istanbul")
    public ResponseEntity<List<RestaurantResponseDTO>> getByNamePizzaAndLocationIstanbul() {
        return ResponseEntity.ok(restaurantService.getByNamePizzaAndLocationIstanbul());
    }
}