package com.gorkem.jpql_practice_example.service.serviceImpl;

import com.gorkem.jpql_practice_example.dto.response.MenuItemResponseDTO;
import com.gorkem.jpql_practice_example.mapper.MenuItemMapper;
import com.gorkem.jpql_practice_example.repositories.MenuItemRepository;
import com.gorkem.jpql_practice_example.service.MenuItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemServiceImpl implements MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final MenuItemMapper menuItemMapper;

    @Override
    public List<MenuItemResponseDTO> getAllMenuItems() {
        return menuItemMapper.toResponseDtoList(menuItemRepository.findAllMenuItems());
    }

    @Override
    public List<MenuItemResponseDTO> getByMenuItemsDown50() {
        return menuItemMapper.toResponseDtoList(menuItemRepository.findByMenuItemsDown50());
    }

    @Override
    public List<MenuItemResponseDTO> getByMenuItemsCategoryId(Long categoryId) {
        return menuItemMapper.toResponseDtoList(menuItemRepository.findByMenuItemsCategoryId(categoryId));
    }

    @Override
    public List<MenuItemResponseDTO> getOrderAllPricesDescending() {
        return menuItemMapper.toResponseDtoList(menuItemRepository.orderAllPricesDescending());
    }

    @Override
    public List<MenuItemResponseDTO> getByNameBurgerMenuItems() {
        return menuItemMapper.toResponseDtoList(menuItemRepository.findByNameBurgerMenuItems());
    }

    @Override
    public List<MenuItemResponseDTO> getMenuItemsBetween20And100() {
        return menuItemMapper.toResponseDtoList(menuItemRepository.findMenuItemsBetween20And100());
    }
}
