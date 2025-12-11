package com.pluralsight.NorthwindTradersAPI.controllers;

import com.pluralsight.NorthwindTradersAPI.models.Category;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@RestController
    public class CategoriesController {

        @GetMapping("/categories")
        public List<Category> getAllProducts() {
            List<Category> products = new ArrayList<>();

            String sql = "SELECT CategoryName, CategoryID FROM Categories";

            return products;
        }
    }


