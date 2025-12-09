package com.pluralsight.NorthwindTradersAPI2.controllers;

import com.pluralsight.NorthwindTradersAPI2.models.Category;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CategoriesController {

    private List<Category> categories;

    public CategoriesController(List<Category> categories) {
        categories = new ArrayList<>();

        categories.add(new Category(1, "Beverages"));
        categories.add(new Category(2, "Seafood"));
        categories.add(new Category(3, "Condiments"));

    }

}
