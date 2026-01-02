package com.jakatra.demokeyclok.mapper;

import com.jakatra.demokeyclok.dto.ProductDTO;
import com.jakatra.demokeyclok.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductDTO toDto(Product product);

    Product toEntity(ProductDTO productDTO);
}
