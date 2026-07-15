package com.fooddeliveryplatform.service;

import com.fooddeliveryplatform.entity.OrderItem;
import java.util.List;

public interface OrderItemService {
    OrderItem createOrderItem(OrderItem entity);
    OrderItem getOrderItemById(Long id);
    List<OrderItem> getAllOrderItems();
    OrderItem updateOrderItem(Long id, OrderItem entity);
    void deleteOrderItem(Long id);
}
