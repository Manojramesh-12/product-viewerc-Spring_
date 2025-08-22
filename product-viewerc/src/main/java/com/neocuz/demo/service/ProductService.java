package com.neocuz.demo.service;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.neocuz.demo.model.Product;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Value("${products.file.path}")
    private Resource productsFile;

    public List<Product> getAllProducts() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(productsFile.getInputStream(), new TypeReference<List<Product>>() {});
    }
}
