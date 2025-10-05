package com.ecommerce.inventorymanage.dto;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class ProductInput {
    private String productName;
    private String category;
    private int price;
    private int stock;
}
