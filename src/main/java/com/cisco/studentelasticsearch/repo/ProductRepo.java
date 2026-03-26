package com.cisco.studentelasticsearch.repo;
import com.cisco.studentelasticsearch.entity.Product;

import java.util.List;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface ProductRepo extends ElasticsearchRepository<Product,Integer> {
	List<Product> findBypName(String pName);
	List<Product> findBypNameContaining(String pName);
}