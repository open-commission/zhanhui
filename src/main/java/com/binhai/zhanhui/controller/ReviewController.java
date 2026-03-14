package com.binhai.zhanhui.controller;

import com.binhai.zhanhui.dto.Result;
import com.binhai.zhanhui.entity.Review;
import com.binhai.zhanhui.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 评价控制器
 */
@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping
    public Result<List<Review>> getAllReviews(
            @RequestParam(required = false) Long customerId,
            @RequestParam(required = false) Long exhibitorId,
            @RequestParam(required = false) Long exhibitionId) {
        List<Review> reviews = reviewService.searchReviews(customerId, exhibitorId, exhibitionId);
        return Result.success(reviews);
    }

    @GetMapping("/{id}")
    public Result<Review> getReviewById(@PathVariable Long id) {
        Review review = reviewService.getReviewById(id);
        return review != null ? Result.success(review) : Result.error("评价不存在");
    }

    @GetMapping("/exhibitor/{exhibitorId}/average")
    public Result<Double> getAverageRating(@PathVariable Long exhibitorId) {
        Double rating = reviewService.getAverageRating(exhibitorId);
        return Result.success(rating != null ? rating : 0.0);
    }

    @PostMapping
    public Result<Review> createReview(@RequestBody Review review) {
        try {
            Review created = reviewService.createReview(review);
            return Result.success(created);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Result<Review> updateReview(@PathVariable Long id, @RequestBody Review review) {
        try {
            Review updated = reviewService.updateReview(id, review);
            return Result.success(updated);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteReview(@PathVariable Long id) {
        try {
            reviewService.deleteReview(id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
