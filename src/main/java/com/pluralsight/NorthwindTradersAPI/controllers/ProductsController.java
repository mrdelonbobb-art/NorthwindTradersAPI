package com.pluralsight.NorthwindTradersAPI.controllers;

import com.pluralsight.NorthwindTradersAPI.dao.ProductDao;
import com.pluralsight.NorthwindTradersAPI.models.Product;
import org.springframework.web.bind.annotation.*;


import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductsController {
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();

        String sql = "SELECT ProductID, ProductName, CategoryID FROM Products";
        return products;
    }


        @GetMapping("/products/{id}")
        public Product findById(@PathVariable int id){
            return ProductDao.findById(id);
        }

        @PostMapping("/products")
        public Product add(@RequestBody Product product){
            return ProductDao.add(product);
        }

        @PutMapping("/products/{id}")
        public void update(@PathVariable int id, @RequestBody Product product){
            ProductDao.updateById(id, product);
        }

        @DeleteMapping("/products/{id}")
        public void delete(@PathVariable int id){
            ProductDao.deleteById(id);
        }

    }


