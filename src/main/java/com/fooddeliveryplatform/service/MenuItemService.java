package com.fooddeliveryplatform.service;

import com.fooddeliveryplatform.entity.MenuItem;
import java.util.List;

public interface MenuItemService {
    MenuItem createMenuItem(MenuItem entity);
    MenuItem getMenuItemById(Long id);
    List<MenuItem> getAllMenuItems();
    MenuItem updateMenuItem(Long id, MenuItem entity);
    void deleteMenuItem(Long id);
}
