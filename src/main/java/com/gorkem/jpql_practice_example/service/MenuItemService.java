package com.gorkem.jpql_practice_example.service;

import com.gorkem.jpql_practice_example.dto.response.MenuItemResponseDTO;
import com.gorkem.jpql_practice_example.entities.MenuItem;

import java.util.List;

public interface MenuItemService {
    List<MenuItemResponseDTO> getAllMenuItems();
    List<MenuItemResponseDTO> getByMenuItemsDown50();
    List<MenuItemResponseDTO> getByMenuItemsCategoryId(Long categoryId);
    List<MenuItemResponseDTO> getOrderAllPricesDescending();
    List<MenuItemResponseDTO> getByNameBurgerMenuItems();
    List<MenuItemResponseDTO> getMenuItemsBetween20And100();

}
