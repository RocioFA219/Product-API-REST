package com.product.application.product_application.controller;
import com.product.application.product_application.model.dto.ProductRequestDto;
import com.product.application.product_application.model.dto.ProductResponseDto;
import com.product.application.product_application.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponseDto> createProduct(@Valid @RequestBody ProductRequestDto productRequestDto){
       ProductResponseDto response = productService.createProduct(productRequestDto);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> findAllProduct(){
        List<ProductResponseDto> list = productService.findAllProduct();
        return ResponseEntity.ok(list);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Long id){
        ProductResponseDto findProduct = productService.getProductById(id);
        return ResponseEntity.ok(findProduct);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDto> editProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDto productRequestDto){
        ProductResponseDto editProduct = productService.editProduct(id, productRequestDto);
        return ResponseEntity.ok(editProduct);
    }
    @DeleteMapping("/{id}")
     public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
