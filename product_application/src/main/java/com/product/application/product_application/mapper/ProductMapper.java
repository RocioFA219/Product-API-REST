package com.product.application.product_application.mapper;

import com.product.application.product_application.model.ProductEntity;
import com.product.application.product_application.model.dto.ProductRequestDto;
import com.product.application.product_application.model.dto.ProductResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    //Convierte la entidad de la DB al DTO de salida
    ProductResponseDto toResponseDto(ProductEntity productEntity);

    //Convierte el DTO de entrada (sin id) a la entidad para poder guardarlos en la DB
    // Le decimos explicitamente a Mapstruct que el ignore el campo id de la entidad desde el request
    @Mapping(target = "id", ignore = true)
    ProductEntity toEntity(ProductRequestDto productRequestDto);
}
