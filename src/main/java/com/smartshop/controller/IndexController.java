package com.smartshop.controller;

import com.smartshop.entity.Product;
import com.smartshop.mapper.OrderMapper;
import com.smartshop.mapper.ReviewMapper;
import com.smartshop.mapper.UserMapper;
import com.smartshop.service.CategoryService;
import com.smartshop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class IndexController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private ReviewMapper reviewMapper;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/welcome")
    public String welcome(Model model) {
        model.addAttribute("productCount", productService.listAllWithCategory().size());
        model.addAttribute("orderCount", orderMapper.countAll());
        model.addAttribute("userCount", userMapper.countActiveUsers());
        model.addAttribute("reviewCount", reviewMapper.countAll());
        return "welcome";
    }

    @GetMapping("/denied")
    public String denied() {
        return "denied";
    }
}
