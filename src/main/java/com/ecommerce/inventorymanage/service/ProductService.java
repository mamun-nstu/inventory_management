package com.ecommerce.inventorymanage.service;


import com.ecommerce.inventorymanage.dto.ProductInput;
import com.ecommerce.inventorymanage.entity.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface ProductService {

    Product addProductToInventory(Product newProduct);

    List<Product> getAllProducts();

    List<Product> getProductsByCategory(String category);

    Product getProductsById(Long id);

    Product updateStockById(Product existingProduct);
}
