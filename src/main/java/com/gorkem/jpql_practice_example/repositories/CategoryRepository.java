package com.gorkem.jpql_practice_example.repositories;

import com.gorkem.jpql_practice_example.entities.Category;
import com.gorkem.jpql_practice_example.entities.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    // 6.Tüm kategorileri getir
    @Query("SELECT c FROM Category c")
    List<Category> findAllCategories();

    // 7.Belirli bir restorana ait kategorileri getir (restaurantId parametresi al)
    @Query("SELECT c FROM Category c WHERE c.restaurant.id = :restaurantId")
    List<Category> findAllCategoriesByRestaurant(@Param("restaurantId") Long restaurantId);

    // 8.Adı "Drinks" olan kategoriyi getir
    @Query("SELECT c FROM Category c WHERE c.name = 'Drinks'")
    List<Category> findByNameDrinks();

    // 9.Kategorileri ada göre Z'den A'ya sıralı getir
    @Query("SELECT c FROM Category c ORDER BY c.name DESC")
    List<Category>  orderAllCategoriesNamesDescending();

}
