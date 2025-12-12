package com.pluralsight.NorthwindTradersAPI.dao;

import com.pluralsight.NorthwindTradersAPI.models.Category;


import java.util.List;

public interface CategoryDao {



    List<Category> getAll();

    static Category findById(int id) {
        return null;
    }

    static void deleteById(int id) {
    }

    static Category add(Category category);

    static void updateById(int id, Category category) {
    }

}