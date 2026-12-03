package com.Ecommerce.Application.server.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.Review;
import com.Ecommerce.Application.repository.ReviewRepository;
import com.Ecommerce.Application.server.ReviewService;

@Service
public class ReviewServiceImpl implements ReviewService {

	private final ReviewRepository repository;

	public ReviewServiceImpl(ReviewRepository repository) {
		this.repository = repository;
	}

	public Review saveReview(Review review) {
		return repository.save(review);
	}

	public List<Review> getAllReviews() {
		return repository.findAll();
	}

	public Review getReviewById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Review not found"));
	}

	public Review updateReview(Long id, Review review) {
		Review old = getReviewById(id);

		old.setRating(review.getRating());
		old.setComment(review.getComment());
		old.setReviewDate(review.getReviewDate());
		old.setUser(review.getUser());
		old.setProduct(review.getProduct());

		return repository.save(old);
	}

	public void deleteReview(Long id) {
		repository.deleteById(id);
	}
}
