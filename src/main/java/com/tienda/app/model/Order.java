package com.tienda.app.model;

import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.*;

import lombok.*;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User userId;

    private Double total;

    private String paymentMethod;
    private String shippingMethod;
    private String couponCode;

    @Column(nullable = false)
    private String status = "PENDING";

    // ✅ SOLO UN TIPO
    @Column(nullable = false)
    private LocalDateTime createdAt;

    @ManyToOne
    private Coupon coupon;

    // ✅ FECHA AUTOMÁTICA AL CREAR
    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items;
}
