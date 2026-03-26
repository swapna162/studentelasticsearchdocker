package com.cisco.studentelasticsearch.service;
import com.cisco.studentelasticsearch.entity.Product;
import com.cisco.studentelasticsearch.repo.ProductRepo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

//import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public Page<Product> getAllProducts(Pageable pageable) {
        return productRepo.findAll(pageable);
    }

    public Product insertProduct(Product product) {
       return productRepo.save(product);
    }
    

public List<Product> searchByName(String name) {
    return productRepo.findBypNameContaining(name);
}

}