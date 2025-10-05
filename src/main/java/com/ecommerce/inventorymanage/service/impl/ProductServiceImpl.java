package com.ecommerce.inventorymanage.service.impl;

import com.ecommerce.inventorymanage.entity.Product;
import com.ecommerce.inventorymanage.repository.ProductRepository;
import com.ecommerce.inventorymanage.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    ProductRepository productRepository;

    @Override
    public Product addProductToInventory(Product newProduct) {
        return productRepository.save(newProduct);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    @Override
    public Product getProductsById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product not found"));
    }

    @Override
    public Product updateStockById(Product existingProduct) {
        return productRepository.save(existingProduct);
    }
}
