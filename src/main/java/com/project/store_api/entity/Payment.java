package com.project.store_api.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "payments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Column(nullable = false)
    private String paymentMethod; // e.g. "CREDIT_CARD", "PAYPAL"

    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false)
    private String status; // e.g. "PAID", "FAILED"
}

