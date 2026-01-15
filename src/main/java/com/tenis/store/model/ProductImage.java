package com.tenis.store.model;
import jakarta.persistence.*;
import lombok.Data;
@Data
@Entity
@Table(name = "product_images")

public class ProductImage {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)

private Long id;
private String url;
private Integer position;

@ManyToOne
private Product product;

    
}
