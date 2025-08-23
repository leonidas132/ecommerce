package com.thomas.ecommerce.repository;

import com.thomas.ecommerce.model.DiscountWindow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface DiscountWindowRepository extends JpaRepository<DiscountWindow, Long> {
    Optional<DiscountWindow> findFirstByStartDateBeforeAndEndDateAfter(LocalDateTime now1, LocalDateTime now2);
}
