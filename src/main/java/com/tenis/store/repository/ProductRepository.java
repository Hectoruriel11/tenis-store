package com.tenis.store.repository;

import com.tenis.store.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Productos activos (los que se muestran en el portafolio)
    List<Product> findByActiveTrue();

}

