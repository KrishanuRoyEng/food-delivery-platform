package com.fooddeliveryplatform.service.impl;

import com.fooddeliveryplatform.entity.DeliveryAgent;
import com.fooddeliveryplatform.repository.DeliveryAgentRepository;
import com.fooddeliveryplatform.service.DeliveryAgentService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.time.LocalDateTime;

@Service
public class DeliveryAgentServiceImpl implements DeliveryAgentService {

    private final DeliveryAgentRepository repository;

    @Autowired
    public DeliveryAgentServiceImpl(DeliveryAgentRepository repository) {
        this.repository = repository;
    }

    @Override
    public DeliveryAgent createDeliveryAgent(DeliveryAgent entity) {
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        return repository.save(entity);
    }

    @Override
    public DeliveryAgent getDeliveryAgentById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("DeliveryAgent not found"));
    }

    @Override
    public List<DeliveryAgent> getAllDeliveryAgents() {
        return repository.findAll();
    }

    @Override
    public DeliveryAgent updateDeliveryAgent(Long id, DeliveryAgent entity) {
        DeliveryAgent existing = getDeliveryAgentById(id);
        existing.setReferenceId(entity.getReferenceId());
        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }

    @Override
    public void deleteDeliveryAgent(Long id) {
        repository.deleteById(id);
    }
}
