package com.tenis.store.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relación con vendedor
    @ManyToOne
    @JoinColumn(name = "seller_id")
    private Seller seller;

    // Datos del cliente
    private String customerName;
    private String customerPhone;

    // Estado del pedido
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    // Total del pedido
    private Double total;

    // Fecha prometida de entrega
    private LocalDateTime deliveryDate;

    // Auditoría
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @OneToMany(
        mappedBy = "order",
        cascade = CascadeType.ALL,
        orphanRemoval = true,
        fetch = FetchType.EAGER
    )
    private List<OrderItem> items;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.status = OrderStatus.PENDING_CONFIRMATION;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
