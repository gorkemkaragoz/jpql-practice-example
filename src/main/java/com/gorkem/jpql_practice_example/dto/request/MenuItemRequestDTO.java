package com.gorkem.jpql_practice_example.dto.request;

public record MenuItemRequestDTO(
        String name,
        Double price,
        Long categoryId
) {}
