package com.gorkem.jpql_practice_example.repositories;

import com.gorkem.jpql_practice_example.entities.MenuItem;
import com.gorkem.jpql_practice_example.entities.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    // 1.Tüm restoranları getir
    @Query("SELECT r FROM Restaurant r")
    List<Restaurant> findAllRestaurants();

    // 2.Adına göre A'dan Z'ye sıralı getir
    @Query("SELECT r FROM Restaurant r ORDER BY r.name ASC")
    List<Restaurant> orderAllRestaurantNamesAscending();

    // 3.Adı "Pizza" içeren restoranları getir
    @Query("SELECT r FROM Restaurant r WHERE r.name LIKE '%Pizza%'")
    List<Restaurant> findByNamePizza();

    // 4.Belirli bir şehirdeki restoranları getir (location parametresi al)
    @Query("SELECT r FROM Restaurant r WHERE r.location = :location")
    List<Restaurant> findByLocation(@Param("location") String location);

    // 5.Adı "Pizza" içeren ve şehri "Istanbul" olan restoranları getir
    @Query("SELECT r FROM Restaurant r WHERE r.name LIKE '%Pizza%' AND r.location = 'Istanbul'")
    List<Restaurant> findByNamePizzaAndLocationIstanbul();

}
