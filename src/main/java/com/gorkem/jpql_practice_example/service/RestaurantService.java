package com.gorkem.jpql_practice_example.service;

import com.gorkem.jpql_practice_example.dto.response.RestaurantResponseDTO;

import java.util.List;

public interface RestaurantService {
    List<RestaurantResponseDTO> getAllRestaurants();
    List<RestaurantResponseDTO> getOrderAllRestaurantNamesAscending();
    List<RestaurantResponseDTO> getByNamePizza();
    List<RestaurantResponseDTO> getByLocation(String location);
    List<RestaurantResponseDTO> getByNamePizzaAndLocationIstanbul();
}
