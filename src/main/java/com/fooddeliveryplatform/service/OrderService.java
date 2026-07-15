package com.fooddeliveryplatform.service;

import com.fooddeliveryplatform.entity.Order;
import java.util.List;

public interface OrderService {
    Order createOrder(Order entity);
    Order getOrderById(Long id);
    List<Order> getAllOrders();
    Order updateOrder(Long id, Order entity);
    void deleteOrder(Long id);
}
