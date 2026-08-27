package org.example.md04_session02_bt2.service;

import lombok.RequiredArgsConstructor;
import org.example.md04_session02_bt2.dto.res.ProductResponseDTO;
import org.example.md04_session02_bt2.entity.Product;
import org.example.md04_session02_bt2.mapper.ProductMapper;
import org.example.md04_session02_bt2.repository.IProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final IProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        return productMapper.toResponseDTO(product);
    }

    public List<ProductResponseDTO> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return productMapper.toResponseDTOList(products);
    }
}
