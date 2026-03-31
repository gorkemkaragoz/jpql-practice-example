package com.gorkem.jpql_practice_example.mapper;

import com.gorkem.jpql_practice_example.dto.request.MenuItemRequestDTO;
import com.gorkem.jpql_practice_example.dto.response.MenuItemResponseDTO;
import com.gorkem.jpql_practice_example.entities.MenuItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MenuItemMapper {
    @Mapping(source = "categoryId", target = "category.id")
    MenuItem toEntity(MenuItemRequestDTO requestDTO);

    @Mapping(source ="category.id", target = "categoryId")
    MenuItemResponseDTO  toResponseDto(MenuItem menuItem);
    List<MenuItemResponseDTO> toResponseDtoList(List<MenuItem> menuItemList);
}
