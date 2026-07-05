package com.smartshop.controller;

import com.smartshop.entity.Review;
import com.smartshop.mapper.ReviewMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/review")
public class ReviewController {

    @Autowired
    private ReviewMapper reviewMapper;

    @PostMapping("/add")
    public String add(@RequestParam Integer productId,
                      @RequestParam(defaultValue = "5") Integer rating,
                      @RequestParam String content,
                      Principal principal) {
        Review review = new Review();
        review.setProductId(productId);
        review.setRating(rating);
        review.setContent(content);
        review.setUsername(principal != null ? principal.getName() : "游客");
        reviewMapper.insert(review);
        return "redirect:/product/detail/" + productId;
    }
}
