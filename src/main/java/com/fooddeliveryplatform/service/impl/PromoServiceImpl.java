package com.fooddeliveryplatform.service.impl;

import com.fooddeliveryplatform.entity.Promo;
import com.fooddeliveryplatform.repository.PromoRepository;
import com.fooddeliveryplatform.service.PromoService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.time.LocalDateTime;

@Service
public class PromoServiceImpl implements PromoService {

    private final PromoRepository repository;

    @Autowired
    public PromoServiceImpl(PromoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Promo createPromo(Promo entity) {
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        return repository.save(entity);
    }

    @Override
    public Promo getPromoById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Promo not found"));
    }

    @Override
    public List<Promo> getAllPromos() {
        return repository.findAll();
    }

    @Override
    public Promo updatePromo(Long id, Promo entity) {
        Promo existing = getPromoById(id);
        existing.setReferenceId(entity.getReferenceId());
        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }

    @Override
    public void deletePromo(Long id) {
        repository.deleteById(id);
    }
}
