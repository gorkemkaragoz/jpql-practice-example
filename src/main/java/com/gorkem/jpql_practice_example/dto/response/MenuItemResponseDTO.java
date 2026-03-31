package com.gorkem.jpql_practice_example.dto.response;

public record MenuItemResponseDTO(
        Long id,
        String name,
        Double price,
        Long categoryId
) {}
