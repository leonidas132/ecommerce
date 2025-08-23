package com.thomas.ecommerce.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter 
@Entity
@Table(name = "discount_windows")
@NoArgsConstructor
@AllArgsConstructor
public class DiscountWindow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Double discountPercentage; // 0.10 -> 10%, 0.50 -> 50%, etc.
}
