package com.sesame.prospection.services;

import com.sesame.prospection.entities.ProductRange;
import com.sesame.prospection.repository.IProductRangeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductRangeServiceImpl implements IProductRangeService {
    @Autowired
    IProductRangeRepository productRangeRepository;
    @Override
    public ProductRange addProductRange(ProductRange productRange) {
        return productRangeRepository.save(productRange);
    }

    @Override
    public List<ProductRange> getAllProductRange() {
        return productRangeRepository.findAll();
    }
}
