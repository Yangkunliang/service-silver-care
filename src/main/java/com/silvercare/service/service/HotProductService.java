package com.silvercare.service.service;

import com.silvercare.service.entity.HotProduct;
import com.silvercare.service.repository.HotProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HotProductService {
    private final HotProductRepository hotProductRepository;
    
    public List<HotProduct> getAllEnabledHotProducts() {
        return hotProductRepository.findByEnabledTrueOrderByOrderIndexAsc();
    }
    
    public HotProduct getHotProductById(Long id) {
        return hotProductRepository.findById(id).orElse(null);
    }
}