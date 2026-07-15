package com.fooddeliveryplatform.service.impl;

import com.fooddeliveryplatform.entity.MenuItem;
import com.fooddeliveryplatform.repository.MenuItemRepository;
import com.fooddeliveryplatform.service.MenuItemService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.time.LocalDateTime;

@Service
public class MenuItemServiceImpl implements MenuItemService {

    private final MenuItemRepository repository;

    @Autowired
    public MenuItemServiceImpl(MenuItemRepository repository) {
        this.repository = repository;
    }

    @Override
    public MenuItem createMenuItem(MenuItem entity) {
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        return repository.save(entity);
    }

    @Override
    public MenuItem getMenuItemById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("MenuItem not found"));
    }

    @Override
    public List<MenuItem> getAllMenuItems() {
        return repository.findAll();
    }

    @Override
    public MenuItem updateMenuItem(Long id, MenuItem entity) {
        MenuItem existing = getMenuItemById(id);
        existing.setReferenceId(entity.getReferenceId());
        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }

    @Override
    public void deleteMenuItem(Long id) {
        repository.deleteById(id);
    }
}
