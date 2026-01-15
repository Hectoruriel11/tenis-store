package com.tenis.store.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.tenis.store.model.Seller;
import com.tenis.store.repository.SellerRepository;

@Service
public class SellerService {
    
    private final SellerRepository sellerRepository;

    public SellerService(SellerRepository sellerRepository) {
        this.sellerRepository = sellerRepository;
    }

    public List<Seller> getAll() {
        return sellerRepository.findAll();
    }

    public Seller create(Seller seller) {
        return sellerRepository.save(seller);
    }
}
