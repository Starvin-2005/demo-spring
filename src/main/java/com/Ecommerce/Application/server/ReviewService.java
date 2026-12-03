package com.Ecommerce.Application.server;

import java.util.List;

import com.Ecommerce.Application.entity.Review;

public interface ReviewService {

	Review saveReview(Review review);

	List<Review> getAllReviews();

	Review getReviewById(Long id);

	Review updateReview(Long id, Review review);

	void deleteReview(Long id);
}
