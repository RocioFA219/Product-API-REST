package com.product.application.product_application.mapper;

import com.product.application.product_application.model.ProductEntity;
import com.product.application.product_application.model.dto.ProductRequestDto;
import com.product.application.product_application.model.dto.ProductResponseDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-15T12:30:31-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public ProductResponseDto toResponseDto(ProductEntity productEntity) {
        if ( productEntity == null ) {
            return null;
        }

        ProductResponseDto.ProductResponseDtoBuilder productResponseDto = ProductResponseDto.builder();

        productResponseDto.id( productEntity.getId() );
        productResponseDto.name( productEntity.getName() );
        productResponseDto.price( productEntity.getPrice() );
        productResponseDto.stock( productEntity.getStock() );

        return productResponseDto.build();
    }

    @Override
    public ProductEntity toEntity(ProductRequestDto productRequestDto) {
        if ( productRequestDto == null ) {
            return null;
        }

        ProductEntity.ProductEntityBuilder productEntity = ProductEntity.builder();

        productEntity.name( productRequestDto.name() );
        productEntity.price( productRequestDto.price() );
        productEntity.stock( productRequestDto.stock() );

        return productEntity.build();
    }
}
