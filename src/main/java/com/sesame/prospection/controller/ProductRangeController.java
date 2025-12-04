package com.sesame.prospection.controller;

import com.sesame.prospection.entities.ProductRange;
import com.sesame.prospection.services.IProductRangeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class ProductRangeController {
    @Autowired
    IProductRangeService productRangeService;



    @GetMapping("/getAllProducts")
    public List<ProductRange> getAllProducts() {
        return productRangeService.getAllProductRange();
    }
    @PostMapping("/addProduct")
    public ProductRange addProduct(@RequestBody ProductRange productRange) {
        return productRangeService.addProductRange(productRange);
    }


}
