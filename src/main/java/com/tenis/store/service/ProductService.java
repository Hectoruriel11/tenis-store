package com.tenis.store.service;

import com.tenis.store.model.Product;
import com.tenis.store.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // 1. Guardar o actualizar producto
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // 2. Listar TODOS los productos (admin)
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 3. Listar solo productos activos (portafolio)
    public List<Product> getActiveProducts() {
        return productRepository.findByActiveTrue();
    }

    // 4. Buscar producto por ID
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // 5. Desactivar producto (NO se borra, solo se oculta)
    public void deactivateProduct(Long id) {
        productRepository.findById(id).ifPresent(product -> {
            product.setActive(false);
            productRepository.save(product);
        });
    }
}
