package com.product.application.product_application.service;

import com.product.application.product_application.exception.ResourceNotFoundException;
import com.product.application.product_application.mapper.ProductMapper;
import com.product.application.product_application.model.ProductEntity;
import com.product.application.product_application.model.dto.ProductRequestDto;
import com.product.application.product_application.model.dto.ProductResponseDto;
import com.product.application.product_application.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Transactional
    @Override
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {
        ProductEntity createProduct = productMapper.toEntity(productRequestDto);
        ProductEntity saved = productRepository.save(createProduct);
        return productMapper.toResponseDto(saved);
    }
    @Transactional(readOnly = true)
    @Override
    public List<ProductResponseDto> findAllProduct() {
        return  productRepository.findAll()
                .stream()
                .map(productMapper::toResponseDto)
                .toList();
    }
    @Transactional(readOnly = true)
    @Override
    public ProductResponseDto getProductById(Long id) {
        ProductEntity getProduct = productRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Product not found with id " + id));
     return productMapper.toResponseDto(getProduct);

    }
    @Transactional
    @Override
    public ProductResponseDto editProduct(Long id, ProductRequestDto productRequestDto) {
        ProductEntity existProduct = productRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Product not found wit id: " + id));
        ProductEntity newProduct = ProductEntity.builder()
                .id(existProduct.getId())
                .name(productRequestDto.name())
                .price(productRequestDto.price())
                .stock(productRequestDto.stock())
                .build();
        ProductEntity updatedProduct = productRepository.save(newProduct);
        return productMapper.toResponseDto(updatedProduct);
    }
    @Transactional
    @Override
    public void deleteProduct(Long id) {
        ProductEntity deleteProduct = productRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Product not found with id: " + id));
        productRepository.deleteById(id);
    }
}
