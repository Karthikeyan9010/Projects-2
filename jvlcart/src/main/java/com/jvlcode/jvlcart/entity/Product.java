package com.jvlcode.jvlcart.entity;

import java.util.List;
import java.util.stream.Collectors;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name = "products")
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	@NotBlank(message = "Name is field is required")
	private String name;
	
	@Column(nullable = false)
	@NotNull(message = "price is field is required")
	@PositiveOrZero(message = "Value must be zero or greater than zero")
	private Double price;
	
	
	private String description;
	
	private String category;
	
	
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	private Double ratings = 0.0;
	
	@NotBlank(message = "seller is field is required")
	private String seller;
	
	@NotNull(message = "stock is field is required")
	private Integer stock;
	
	
	
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "product_id")
	private List<ProductImage> images;
	
	public List<ProductImage> getImages() {
		return images;
	}
	public void setImages(List<ProductImage> images) {
		this.images = images;
	}
	
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "product_id")
	private List<ProductReview> reviews;

	
	
	public List<ProductReview> getReviews(){
		return reviews;
	}
	
	public void setReviews(List<ProductReview> reviews) {
		this.reviews = reviews;
	}
	
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Double getRatings() {
		return ratings;
	}
	public void setRatings(Double ratings) {
		this.ratings = ratings;
	}
	public String getSeller() {
		return seller;
	}
	public void setSeller(String seller) {
		this.seller = seller;
	}
	public Integer getStock() {
		return stock;
	}
	public void setStock(Integer stock) {
		this.stock = stock;
	}
	
	
	public Product(Long id, String name, Double price, String description,String category, Double ratings, String seller, Integer stock, List<String> images) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.description = description;
		this.category = category;
		this.ratings = ratings;
		this.seller = seller;
		this.stock = stock;
		
		//this.images = images.stream().map(url -> new ProductImage(url,this)).collect(Collectors.toList());
		
		if (images != null) {
	        this.images = images.stream()
	                .map(url -> new ProductImage(url, this))
	                .collect(Collectors.toList());
	    } else {
	        this.images = List.of(); // empty list
	    }
	}
		
	
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Integer getNumOfReviews() {
		// TODO Auto-generated method stub
		return null;
	}
	
	public Object getComment() {
		// TODO Auto-generated method stub
		return null;
	}
	public Object getRating() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	
	
	

}
