package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.Review;
import com.Ecommerce.Application.server.ReviewService;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

	private final ReviewService service;

	public ReviewController(ReviewService service) {
		this.service = service;
	}

	@PostMapping
	public Review save(@RequestBody Review review) {
		return service.saveReview(review);
	}

	@GetMapping
	public List<Review> getAll() {
		return service.getAllReviews();
	}

	@GetMapping("/{id}")
	public Review getById(@PathVariable Long id) {
		return service.getReviewById(id);
	}

	@PutMapping("/{id}")
	public Review update(@PathVariable Long id, @RequestBody Review review) {
		return service.updateReview(id, review);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteReview(id);
		return "Review deleted successfully";
	}
}
