
package com.tenis.store.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.tenis.store.model.Seller;
import com.tenis.store.service.SellerService;

@RestController
@RequestMapping("/api/sellers")
@CrossOrigin(origins = "*")//permite que el frontend acceda sin error CORS


public class SellerController {
 private final SellerService sellerService;
 
 public SellerController(SellerService sellerService){
    this.sellerService = sellerService;
 }

 @GetMapping
 public List<Seller> getAll(){
    return sellerService.getAll();
 }

 @PostMapping
 public Seller create (@RequestBody Seller seller){
    return sellerService.create(seller);
 }
}
