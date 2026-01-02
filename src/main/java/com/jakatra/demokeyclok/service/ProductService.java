package com.jakatra.demokeyclok.service;

import com.jakatra.demokeyclok.dto.ProductDTO;
import com.jakatra.demokeyclok.entity.Product;
import com.jakatra.demokeyclok.mapper.ProductMapper;
import com.jakatra.demokeyclok.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public List<ProductDTO> findAll() {
        return productRepository.findAll().stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }

    public ProductDTO save(ProductDTO productDTO) {
        Product product = productMapper.toEntity(productDTO);
        return productMapper.toDto(productRepository.save(product));
    }

    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }
}
