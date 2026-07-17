package com.product.application.product_application.service;

import com.product.application.product_application.model.ProductEntity;
import com.product.application.product_application.model.dto.ProductRequestDto;
import com.product.application.product_application.model.dto.ProductResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ProductService {
    ProductResponseDto createProduct(ProductRequestDto productRequestDto);
    List<ProductResponseDto> findAllProduct();
    ProductResponseDto getProductById(Long id);
    ProductResponseDto editProduct(Long id, ProductRequestDto productRequestDto);
    void deleteProduct(Long id);
}
