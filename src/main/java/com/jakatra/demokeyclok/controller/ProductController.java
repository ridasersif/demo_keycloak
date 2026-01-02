package com.jakatra.demokeyclok.controller;

import com.jakatra.demokeyclok.dto.ProductDTO;
import com.jakatra.demokeyclok.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    @PreAuthorize("hasAnyRole('user','admin')")
    public List<ProductDTO> getAll() {
        return productService.findAll();
    }

    @PostMapping
    @PreAuthorize("hasRole('admin')")
    public ProductDTO create(@RequestBody ProductDTO productDTO) {
        return productService.save(productDTO);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public void delete(@PathVariable Long id) {
        productService.deleteById(id);
    }
}
