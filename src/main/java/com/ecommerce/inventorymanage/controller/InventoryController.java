package com.ecommerce.inventorymanage.controller;


import com.ecommerce.inventorymanage.dto.ProductInput;
import com.ecommerce.inventorymanage.entity.Product;
import com.ecommerce.inventorymanage.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.Arguments;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class InventoryController {

    @Autowired
    ProductService productService;

    @QueryMapping
    public List<Product> getAllProducts(){
       return productService.getAllProducts();
    }

    @MutationMapping
    public Product addProductToInventory(@Argument("productInput") ProductInput productInput) {

        Product newProduct = new Product();
        newProduct.setProductName(productInput.getProductName());
        newProduct.setCategory(productInput.getCategory());
        newProduct.setPrice(productInput.getPrice());
        newProduct.setStock(productInput.getStock());

        return productService.addProductToInventory(newProduct);
    }


    @QueryMapping
    public List<Product> getProductsByCategory(@Argument String category) {
        return productService.getProductsByCategory(category);
    }

    @QueryMapping
    public Product getProductsById(@Argument Long id) {
        return productService.getProductsById(id);
    }



    @MutationMapping
    public Product updateStockById(@Argument Long id, @Argument Integer newStock) {

        Product existingProduct = productService.getProductsById(id);

        if (existingProduct!=null) {
            existingProduct.setStock(existingProduct.getStock()+newStock);
        }
        return productService.updateStockById(existingProduct);
    }


}
