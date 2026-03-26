package com.cisco.studentelasticsearch.entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

//@AllArgsConstructor
//@NoArgsConstructor
//@Data
@Document(indexName = "product_index")

public class Product {

	 @Id
	private int id;
	 
	 @Field(type = FieldType.Text)
    private String pName;

    private int qty;

    private double price ;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	

	public String getPName() {
		return pName;
	}

	public void setPName(String pName) {
		this.pName = pName;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", pName=" + pName + ", qty=" + qty + ", price=" + price + "]";
	}

	public Product() {
		super();
		System.out.println("hello product const####@@@@&&&");
		
		// TODO Auto-generated constructor stub
	}

	public Product(int id, String pName, int qty, double price) {
		super();
		this.id = id;
		this.pName = pName;
		this.qty = qty;
		this.price = price;
	}

	
	
}