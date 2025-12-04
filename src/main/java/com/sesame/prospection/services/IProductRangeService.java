package com.sesame.prospection.services;

import com.sesame.prospection.entities.ProductRange;

import java.util.List;

public interface IProductRangeService {
    public ProductRange addProductRange(ProductRange productRange);
    public List<ProductRange> getAllProductRange();
}
