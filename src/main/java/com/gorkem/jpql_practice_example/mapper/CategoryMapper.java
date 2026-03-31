package com.gorkem.jpql_practice_example.mapper;

import com.gorkem.jpql_practice_example.dto.request.CategoryRequestDTO;
import com.gorkem.jpql_practice_example.dto.response.CategoryResponseDTO;
import com.gorkem.jpql_practice_example.entities.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    @Mapping(source = "restaurantId", target = "restaurant.id")
    Category toEntity(CategoryRequestDTO requestDTO);

    @Mapping(source = "restaurant.id", target = "restaurantId")
    CategoryResponseDTO toResponseDto(Category category);
    List<CategoryResponseDTO> toResponseDtoList(List<Category> categoryList);
}
