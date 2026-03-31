package com.gorkem.jpql_practice_example.service.serviceImpl;

import com.gorkem.jpql_practice_example.dto.response.RestaurantResponseDTO;
import com.gorkem.jpql_practice_example.mapper.RestaurantMapper;
import com.gorkem.jpql_practice_example.repositories.RestaurantRepository;
import com.gorkem.jpql_practice_example.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final RestaurantMapper restaurantMapper;

    @Override
    public List<RestaurantResponseDTO> getAllRestaurants() {
        return restaurantMapper.toResponseDtoList(restaurantRepository.findAllRestaurants());
    }

    @Override
    public List<RestaurantResponseDTO> getOrderAllRestaurantNamesAscending() {
        return restaurantMapper.toResponseDtoList(restaurantRepository.orderAllRestaurantNamesAscending());
    }

    @Override
    public List<RestaurantResponseDTO> getByNamePizza() {
        return restaurantMapper.toResponseDtoList(restaurantRepository.findByNamePizza());
    }

    @Override
    public List<RestaurantResponseDTO> getByLocation(String location) {
        return restaurantMapper.toResponseDtoList(restaurantRepository.findByLocation(location));
    }

    @Override
    public List<RestaurantResponseDTO> getByNamePizzaAndLocationIstanbul() {
        return restaurantMapper.toResponseDtoList(restaurantRepository.findByNamePizzaAndLocationIstanbul());
    }
}