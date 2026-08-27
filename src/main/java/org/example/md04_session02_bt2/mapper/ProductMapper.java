package org.example.md04_session02_bt2.mapper;

import org.example.md04_session02_bt2.dto.res.ProductResponseDTO;
import org.example.md04_session02_bt2.entity.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponseDTO toResponseDTO(Product product);
    List<ProductResponseDTO> toResponseDTOList(List<Product> products);
}
