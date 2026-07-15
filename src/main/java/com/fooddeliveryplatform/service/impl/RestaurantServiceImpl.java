package com.fooddeliveryplatform.service.impl;

import com.fooddeliveryplatform.entity.Restaurant;
import com.fooddeliveryplatform.repository.RestaurantRepository;
import com.fooddeliveryplatform.service.RestaurantService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.time.LocalDateTime;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository repository;

    @Autowired
    public RestaurantServiceImpl(RestaurantRepository repository) {
        this.repository = repository;
    }

    @Override
    public Restaurant createRestaurant(Restaurant entity) {
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        return repository.save(entity);
    }

    @Override
    public Restaurant getRestaurantById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Restaurant not found"));
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        return repository.findAll();
    }

    @Override
    public Restaurant updateRestaurant(Long id, Restaurant entity) {
        Restaurant existing = getRestaurantById(id);
        existing.setReferenceId(entity.getReferenceId());
        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }

    @Override
    public void deleteRestaurant(Long id) {
        repository.deleteById(id);
    }
}
