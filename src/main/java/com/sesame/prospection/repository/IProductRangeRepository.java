package com.sesame.prospection.repository;

import com.sesame.prospection.entities.ProductRange;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IProductRangeRepository extends JpaRepository<ProductRange, Long> {
    List<ProductRange> findByProductNameIn(List<String> productNames);
}
