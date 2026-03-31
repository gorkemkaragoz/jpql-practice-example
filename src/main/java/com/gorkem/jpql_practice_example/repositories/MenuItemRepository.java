package com.gorkem.jpql_practice_example.repositories;

import com.gorkem.jpql_practice_example.entities.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    // 10.Tüm menu item'larını getir
    @Query("SELECT m FROM MenuItem m")
    List<MenuItem> findAllMenuItems();

    // 11.Fiyatı 50.0'den düşük olanları getir
    @Query("SELECT m FROM MenuItem m WHERE m.price < 50.0")
    List<MenuItem> findByMenuItemsDown50();

    // 12.Belirli bir kategoriye ait menu item'larını getir (categoryId parametresi al)
    @Query("SELECT m FROM MenuItem m WHERE m.category.id = :categoryId")
    List<MenuItem> findByMenuItemsCategoryId(@Param("categoryId") Long categoryId);

    // 13.Fiyatı en yüksekten en düşüğe sıralı getir
    @Query("SELECT m FROM MenuItem m ORDER BY m.price DESC")
    List<MenuItem> orderAllPricesDescending();

    // 14.Adında "Burger" geçen menu item'larını getir
    @Query("SELECT m FROM MenuItem m WHERE m.name LIKE '%Burger%'")
    List<MenuItem> findByNameBurgerMenuItems();

    // 15.Fiyatı 20.0 ile 100.0 arasında olanları getir
    @Query("SELECT m FROM MenuItem m WHERE m.price BETWEEN 20.0 AND 100.0")
    List<MenuItem> findMenuItemsBetween20And100();
}
