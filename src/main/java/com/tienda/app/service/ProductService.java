package com.tienda.app.service;

import java.util.List;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.tienda.app.model.Product;
import com.tienda.app.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service @RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repo;

    public Product findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }



    public Product save(Product p) {
        if (p.getPrice() < 0) throw new RuntimeException("Precio negativo");
        if (p.getStock() < 0) throw new RuntimeException("Stock negativo");
        return repo.save(p);
    }

    public void reduceStock(Long productId, int qty) {
        Product p = findById(productId);
        if (p.getStock() < qty) throw new RuntimeException("Stock insuficiente");
        p.setStock(p.getStock() - qty);
        repo.save(p);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

public Page<Product> findAllActivePaged(int page, int size) {
    Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
    return repo.findByActiveTrue(pageable);
}

}

