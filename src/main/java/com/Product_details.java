package com;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import org.springframework.stereotype.Component;

@Entity
@Component
public class Product_details {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="Product_Id")
	private int Id;
	@Column(nullable=false,unique=true)
	private String Product_Name;
	@Column(nullable=false)
	private double Product_Price;
	@Column(nullable=false)
	private String Product_Category;
	
	public Product_details(int id, String product_Name, double product_Price, String product_Category) {
		Id = id;
		Product_Name = product_Name;
		Product_Price = product_Price;
		Product_Category = product_Category;
	}

	public Product_details() {
	}

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getProduct_Name() {
		return Product_Name;
	}

	public void setProduct_Name(String product_Name) {
		Product_Name = product_Name;
	}

	public double getProduct_Price() {
		return Product_Price;
	}

	public void setProduct_Price(double product_Price) {
		Product_Price = product_Price;
	}

	public String getProduct_Category() {
		return Product_Category;
	}

	public void setProduct_Category(String product_Category) {
		Product_Category = product_Category;
	}

	@Override
	public String toString() {
		return "Product_details [Product_Id=" + Id + ", Product_Name=" + Product_Name + ", Product_Price=" + Product_Price
				+ ", Product_Category=" + Product_Category + "]";
	}
	
	

}
