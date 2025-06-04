package com.example.techshop.service;

import com.example.techshop.domain.Review;
import com.example.techshop.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public List<Review> findAll(){return reviewRepository.findAll();}

    public Review findById(long id){
        return reviewRepository.findById(id).orElse(null);
    }

    public Review saveReview(Review review) {
        return reviewRepository.save(review);
    }

    public List<Review> findByProductId(long productId) {
        return reviewRepository.findByProductId(productId);
    }

    public List<Review> getRecentReviews(int i){
        List<Review> reviews = reviewRepository.findAll();
        reviews.sort((r1,r2) -> r2.getCreateDate().compareTo(r1.getCreateDate()));
        return reviews.stream().limit(i).collect(Collectors.toList());
    }

    public void deleteReviewByID(Long id) {
        reviewRepository.deleteById(id);
    }
}
