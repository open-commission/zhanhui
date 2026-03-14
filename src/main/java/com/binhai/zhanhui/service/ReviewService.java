package com.binhai.zhanhui.service;

import com.binhai.zhanhui.entity.Review;
import com.binhai.zhanhui.mapper.ReviewMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 评价服务
 */
@Service
public class ReviewService {

    @Autowired
    private ReviewMapper reviewMapper;

    public Review getReviewById(Long id) {
        return reviewMapper.selectById(id);
    }

    public List<Review> getReviewsByExhibitorId(Long exhibitorId) {
        return reviewMapper.selectByExhibitorId(exhibitorId);
    }

    public List<Review> getReviewsByExhibitionId(Long exhibitionId) {
        return reviewMapper.selectByExhibitionId(exhibitionId);
    }

    public List<Review> searchReviews(Long customerId, Long exhibitorId, Long exhibitionId) {
        return reviewMapper.selectByCondition(customerId, exhibitorId, exhibitionId);
    }

    public Double getAverageRating(Long exhibitorId) {
        return reviewMapper.selectAverageRating(exhibitorId);
    }

    @Transactional
    public Review createReview(Review review) {
        reviewMapper.insert(review);
        return review;
    }

    @Transactional
    public Review updateReview(Long id, Review review) {
        Review existing = reviewMapper.selectById(id);
        if (existing == null) {
            throw new RuntimeException("评价不存在");
        }
        review.setId(id);
        reviewMapper.update(review);
        return review;
    }

    @Transactional
    public void deleteReview(Long id) {
        reviewMapper.delete(id);
    }
}
