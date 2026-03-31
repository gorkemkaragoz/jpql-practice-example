package com.gorkem.jpql_practice_example.controller;

import com.gorkem.jpql_practice_example.dto.response.MenuItemResponseDTO;
import com.gorkem.jpql_practice_example.service.MenuItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu-items")
@RequiredArgsConstructor
public class MenuItemController {

    private final MenuItemService menuItemService;

    @GetMapping
    public ResponseEntity<List<MenuItemResponseDTO>> getAllMenuItems() {
        return ResponseEntity.ok(menuItemService.getAllMenuItems());
    }

    @GetMapping("/cheap")
    public ResponseEntity<List<MenuItemResponseDTO>> getByMenuItemsDown50() {
        return ResponseEntity.ok(menuItemService.getByMenuItemsDown50());
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<MenuItemResponseDTO>> getByMenuItemsCategoryId(@PathVariable Long categoryId) {
        return ResponseEntity.ok(menuItemService.getByMenuItemsCategoryId(categoryId));
    }

    @GetMapping("/sorted")
    public ResponseEntity<List<MenuItemResponseDTO>> getOrderAllPricesDescending() {
        return ResponseEntity.ok(menuItemService.getOrderAllPricesDescending());
    }

    @GetMapping("/burger")
    public ResponseEntity<List<MenuItemResponseDTO>> getByNameBurgerMenuItems() {
        return ResponseEntity.ok(menuItemService.getByNameBurgerMenuItems());
    }

    @GetMapping("/between")
    public ResponseEntity<List<MenuItemResponseDTO>> getMenuItemsBetween20And100() {
        return ResponseEntity.ok(menuItemService.getMenuItemsBetween20And100());
    }
}