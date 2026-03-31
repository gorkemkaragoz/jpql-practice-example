package com.gorkem.jpql_practice_example.service;

import com.gorkem.jpql_practice_example.dto.response.CategoryResponseDTO;

import java.util.List;

public interface CategoryService {

    List<CategoryResponseDTO> getAllCategories();
    List<CategoryResponseDTO> getAllCategoriesByRestaurant(Long restaurantId);
    List<CategoryResponseDTO> getByNameDrinks();
    List<CategoryResponseDTO> getOrderAllCategoriesNamesDescending();

}
