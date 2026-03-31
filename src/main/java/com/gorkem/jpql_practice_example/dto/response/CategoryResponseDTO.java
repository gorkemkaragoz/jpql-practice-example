package com.gorkem.jpql_practice_example.dto.response;

public record CategoryResponseDTO(
        Long id,
        String name,
        Long restaurantId
) {}
