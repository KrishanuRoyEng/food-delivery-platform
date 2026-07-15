package com.fooddeliveryplatform.service.impl;

import com.fooddeliveryplatform.entity.OrderItem;
import com.fooddeliveryplatform.repository.OrderItemRepository;
import com.fooddeliveryplatform.service.OrderItemService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.time.LocalDateTime;

@Service
public class OrderItemServiceImpl implements OrderItemService {

    private final OrderItemRepository repository;

    @Autowired
    public OrderItemServiceImpl(OrderItemRepository repository) {
        this.repository = repository;
    }

    @Override
    public OrderItem createOrderItem(OrderItem entity) {
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        return repository.save(entity);
    }

    @Override
    public OrderItem getOrderItemById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("OrderItem not found"));
    }

    @Override
    public List<OrderItem> getAllOrderItems() {
        return repository.findAll();
    }

    @Override
    public OrderItem updateOrderItem(Long id, OrderItem entity) {
        OrderItem existing = getOrderItemById(id);
        existing.setReferenceId(entity.getReferenceId());
        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }

    @Override
    public void deleteOrderItem(Long id) {
        repository.deleteById(id);
    }
}
