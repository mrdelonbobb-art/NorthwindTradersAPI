package com.pluralsight.NorthwindTradersAPI.controllers;

import com.pluralsight.NorthwindTradersAPI.dao.CategoryDao;
import com.pluralsight.NorthwindTradersAPI.models.Category;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
    public class CategoriesController {

        @GetMapping("/categories")
        public List<Category> getAllCategories() {
            List<Category> categories = new ArrayList<>();

            String sql = "SELECT CategoryName, CategoryID FROM Categories";

            return categories;
        }
    @GetMapping("/categories/{id}")
    public Category findById(@PathVariable int id){
        Category byId;
        byId = CategoryDao.findById(id);
        return byId;
    }

    @PostMapping("/categories")
    public Category add(@RequestBody Category category){
        Category add;
        add = CategoryDao.add(category);
        return add;
    }

    @PutMapping("/categories/{id}")
    public void update(@PathVariable int id, @RequestBody Category category){
        CategoryDao.updateById(id, category);
    }

    @DeleteMapping("/categories/{id}")
    public void delete(@PathVariable int id){
        CategoryDao.deleteById(id);
    }
}



