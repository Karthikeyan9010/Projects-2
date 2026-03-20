package com.jvlcode.jvlcart.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductReviewDto {
	
	@NotNull(message = "Product ID is required")
	private Long productId;
	
	@NotBlank(message = "Comment Cannot be blank.")
	private String Comment;
	
	@NotNull(message = "Rating is required")
	private Double rating;


	

	public String getComment() {
		return Comment;
	}

	public void setComment(String Comment) {
		this.Comment = Comment;
	}

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
		
	}

	

}
