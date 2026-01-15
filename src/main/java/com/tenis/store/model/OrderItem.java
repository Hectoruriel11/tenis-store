package com.tenis.store.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Producto real
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    // Variante elegida
    private String color;
    private String size;

    // Precio al momento de la venta
    private Double price;

    private Integer quantity;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
}
