package com.tenis.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tenis.store.model.Seller;

public interface SellerRepository extends JpaRepository<Seller, Long>{
    
}