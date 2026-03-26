package com.cisco.studentelasticsearch.controller;
import com.cisco.studentelasticsearch.entity.Product;
import com.cisco.studentelasticsearch.service.ProductService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/apis")
public class Studentrestcontrollerelastic {

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public Page<Product> getAllProducts(Pageable pageable) {
    	System.out.println("hello getall elasticserach methd kola new 7.7");
        return productService.getAllProducts(pageable);
    }

    @PostMapping("/insert")
    public Product insertProduct(@RequestBody Product product) {
    	System.out.println("hello insertProduct elasticserach methd");
        return  productService.insertProduct(product);
    }
    @GetMapping("/search")
    public List<Product> search(@RequestParam String name) {
    	System.out.println("hello search elasticserach methd");
        return productService.searchByName(name);
    }
}


