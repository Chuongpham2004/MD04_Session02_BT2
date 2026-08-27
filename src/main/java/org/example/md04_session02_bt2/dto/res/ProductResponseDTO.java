package org.example.md04_session02_bt2.dto.res;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductResponseDTO {
    private Long id;
    private String name;
    private BigDecimal sellPrice;
}
