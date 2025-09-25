package com.example.Rest_Template_product.controller;

import com.example.Rest_Template_product.entity.Product;
import com.example.Rest_Template_product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private ProductService productService;


    @PostMapping()
    public ResponseEntity<Product> createProduct( @RequestHeader("X-Authenticated-User") @RequestBody Product product){
        Product product1= productService.createProduct(product);
        return new ResponseEntity<>(product1, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@RequestHeader("X-Authenticated-User") @RequestParam Long id){
        Product product1= productService.getProduct(id);
        return new ResponseEntity<>(product1,HttpStatus.OK);
    }
}
