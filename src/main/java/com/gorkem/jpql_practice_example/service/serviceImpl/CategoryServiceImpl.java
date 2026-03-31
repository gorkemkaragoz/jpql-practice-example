package com.gorkem.jpql_practice_example.service.serviceImpl;

import com.gorkem.jpql_practice_example.dto.response.CategoryResponseDTO;
import com.gorkem.jpql_practice_example.mapper.CategoryMapper;
import com.gorkem.jpql_practice_example.repositories.CategoryRepository;
import com.gorkem.jpql_practice_example.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        return categoryMapper.toResponseDtoList(categoryRepository.findAllCategories());
    }

    @Override
    public List<CategoryResponseDTO> getAllCategoriesByRestaurant(Long restaurantId) {
        return categoryMapper.toResponseDtoList(categoryRepository.findAllCategoriesByRestaurant(restaurantId));
    }

    @Override
    public List<CategoryResponseDTO> getByNameDrinks() {
        return categoryMapper.toResponseDtoList(categoryRepository.findByNameDrinks());
    }

    @Override
    public List<CategoryResponseDTO> getOrderAllCategoriesNamesDescending() {
        return categoryMapper.toResponseDtoList(categoryRepository.orderAllCategoriesNamesDescending());
    }
}