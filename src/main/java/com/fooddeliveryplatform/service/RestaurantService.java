package com.fooddeliveryplatform.service;

import com.fooddeliveryplatform.entity.Restaurant;
import java.util.List;

public interface RestaurantService {
    Restaurant createRestaurant(Restaurant entity);
    Restaurant getRestaurantById(Long id);
    List<Restaurant> getAllRestaurants();
    Restaurant updateRestaurant(Long id, Restaurant entity);
    void deleteRestaurant(Long id);
}
