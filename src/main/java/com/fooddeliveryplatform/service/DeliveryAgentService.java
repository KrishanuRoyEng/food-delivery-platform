package com.fooddeliveryplatform.service;

import com.fooddeliveryplatform.entity.DeliveryAgent;
import java.util.List;

public interface DeliveryAgentService {
    DeliveryAgent createDeliveryAgent(DeliveryAgent entity);
    DeliveryAgent getDeliveryAgentById(Long id);
    List<DeliveryAgent> getAllDeliveryAgents();
    DeliveryAgent updateDeliveryAgent(Long id, DeliveryAgent entity);
    void deleteDeliveryAgent(Long id);
}
