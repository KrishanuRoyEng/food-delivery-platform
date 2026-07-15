package com.fooddeliveryplatform.service;

import com.fooddeliveryplatform.entity.Promo;
import java.util.List;

public interface PromoService {
    Promo createPromo(Promo entity);
    Promo getPromoById(Long id);
    List<Promo> getAllPromos();
    Promo updatePromo(Long id, Promo entity);
    void deletePromo(Long id);
}
