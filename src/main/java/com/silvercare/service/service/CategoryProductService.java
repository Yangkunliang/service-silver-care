package com.silvercare.service.service;

import com.silvercare.service.entity.CategoryProduct;
import com.silvercare.service.repository.CategoryProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryProductService {
    private final CategoryProductRepository categoryProductRepository;
    
    public List<CategoryProduct> getAllEnabledCategoryProducts() {
        return categoryProductRepository.findByEnabledTrueOrderByCategoryNameAscOrderIndexAsc();
    }
}