package com.jvlcode.jvlcart.dto;

import java.util.List;

import com.jvlcode.jvlcart.entity.ProductImage;

public class ProductDto {
	
	private Long id;
	
	private String name;
	
	
	public void Product() {
		
	}
	
	private Double price;
	private String category;
	
	private Double ratings = 0.0;
	
	private String seller;
	
	private Integer stock;
	
	private String Description;

	
	public String getDescription() {
		return Description;
	}

	public void setDescription(String description) {
		Description = description;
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

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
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

	public Integer getNumOfReviews() {
		return numOfReviews;
	}

	public void setNumOfReviews1(Integer numOfReviews) {
		this.numOfReviews = numOfReviews;
	}

	public List<ProductImageDto> getImages() {
		return images;
	}

	public void setImages(List<ProductImageDto> imageDtos) {
		this.images = imageDtos;
	}

	public List<ProductReviewDto> getReviews() {
		return reviews;
	}

	public void setReviews(List<ProductReviewDto> reviews) {
		this.reviews = reviews;
	}

	private Integer numOfReviews = 0;
	
	private List<ProductImageDto> images;
	
	private List<ProductReviewDto> reviews;


	public void setNumOfReviews(Integer numOfReviews2) {
		
		
	}

}
