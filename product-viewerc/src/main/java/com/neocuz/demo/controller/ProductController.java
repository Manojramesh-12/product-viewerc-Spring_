package com.neocuz.demo.controller;


import com.neocuz.demo.model.Product;
import com.neocuz.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Product> getAllProducts() throws IOException {
        return productService.getAllProducts();
    }
}
