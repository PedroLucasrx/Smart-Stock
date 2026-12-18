
package com.smartstock.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20, insertable = false)
    private OrderStatus status;

    @Column(name = "total_amount", nullable = false, precision = 12, scale = 2, insertable = false)
    private BigDecimal totalAmount;

    @Column(name = "expires_at")
    private OffsetDateTime expiresAt;

    @Column(name = "shipping_postal_code", nullable = false, length = 10)
    private String shippingPostalCode;

    @Column(name = "shipping_street", nullable = false, length = 150)
    private String shippingStreet;

    @Column(name = "shipping_number", nullable = false, length = 20)
    private String shippingNumber;

    @Column(name = "shipping_complement", length = 100)
    private String shippingComplement;

    @Column(name = "shipping_neighborhood", nullable = false, length = 100)
    private String shippingNeighborhood;

    @Column(name = "shipping_city", nullable = false, length = 100)
    private String shippingCity;

    @Column(name = "shipping_state", nullable = false, length = 2)
    private String shippingState;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false, insertable = false, updatable = false)
    private OffsetDateTime updatedAt;

    @OneToMany(mappedBy = "order", fetch = FetchType.LAZY)
    private List<OrderItem> items = new ArrayList<>();
}

