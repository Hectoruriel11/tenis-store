package com.tenis.store.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data;
@Data
@Entity

public class Seller {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private String name;
  
}
