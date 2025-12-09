package com.tienda.app.controller;


import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tienda.app.model.Product;
import com.tienda.app.service.ProductService;


import lombok.RequiredArgsConstructor;
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:4321")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @GetMapping
    public Page<Product> getPaged(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "24") int size
    ) {
        return service.findAllActivePaged(page, size);
    }

    @GetMapping("/{id}")
    public Product getOne(@PathVariable Long id){
        return service.findById(id);
    }
}
