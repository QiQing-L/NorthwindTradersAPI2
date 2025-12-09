package com.pluralsight.NorthwindTradersAPI2.controllers;

import com.pluralsight.NorthwindTradersAPI2.models.Product;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@RestController
public class ProductsController {

    private List<Product> products;

    public ProductsController(List<Product> products) {
        products = new ArrayList<>();

        products.add(new Product(1, "Jelly Fish", 2, 9.55 ));
        products.add(new Product(2, "Black Tea", 1, 12.00));
        products.add(new Product(3,"duck sauces", 3, 1.16));

    }

    @RequestMapping(path = "/products", method = RequestMethod.GET)
    public List<Product> getAllProducts(){
        return products;
    }

    @RequestMapping(path = "/products/{productId}", method = RequestMethod.GET)
    public Product getProductById(@PathVariable int productId){
        for(Product product : products){
            if(product.getProductId() == productId){
                return product;
            }
        }
        return null;
    }
}
