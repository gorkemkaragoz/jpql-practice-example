package com.gorkem.jpql_practice_example.mapper;

import com.gorkem.jpql_practice_example.dto.request.RestaurantRequestDTO;
import com.gorkem.jpql_practice_example.dto.response.RestaurantResponseDTO;
import com.gorkem.jpql_practice_example.entities.Restaurant;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RestaurantMapper {

    Restaurant toEntity(RestaurantRequestDTO requestDTO);
    RestaurantResponseDTO toResponseDto(Restaurant restaurant);
    List<RestaurantResponseDTO> toResponseDtoList(List<Restaurant> restaurantList);
}
