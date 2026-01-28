package com.silvercare.service.repository;

import com.silvercare.service.entity.CategoryProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CategoryProductRepository extends JpaRepository<CategoryProduct, Long> {
    List<CategoryProduct> findByEnabledTrueOrderByCategoryNameAscOrderIndexAsc();
}