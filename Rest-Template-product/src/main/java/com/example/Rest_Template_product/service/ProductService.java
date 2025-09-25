package com.example.Rest_Template_product.service;

import com.example.Rest_Template_product.entity.Product;
import com.example.Rest_Template_product.repo.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepo;

    public Product createProduct(Product product){
        return productRepo.save(product);
    }


    public Product getProduct(Long id){
        return productRepo.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
    }


}
