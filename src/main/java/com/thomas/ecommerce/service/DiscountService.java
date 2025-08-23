package com.thomas.ecommerce.service;

import com.thomas.ecommerce.model.DiscountWindow;
import com.thomas.ecommerce.repository.DiscountWindowRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class DiscountService {
    private final DiscountWindowRepository discountWindowRepository;

    public DiscountService(
    		DiscountWindowRepository discountWindowRepository
    ) {
        this.discountWindowRepository = discountWindowRepository;
    }

    public DiscountWindow getActiveDiscountWindow() {
        return discountWindowRepository
                .findFirstByStartDateBeforeAndEndDateAfter(LocalDateTime.now(), LocalDateTime.now())
                .orElse(null);
    }
}
