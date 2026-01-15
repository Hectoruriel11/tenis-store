package com.tenis.store.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(
    name = "inventory",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"product_id", "color", "size"}
    )
)
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Product product;

    @Column(nullable = false)
    private String color;

    @Column(nullable = false)
    private String size;

    @Column(nullable = false)
    private Integer quantity;
}

