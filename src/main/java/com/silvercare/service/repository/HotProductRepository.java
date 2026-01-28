package com.silvercare.service.repository;

import com.silvercare.service.entity.HotProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HotProductRepository extends JpaRepository<HotProduct, Long> {
    List<HotProduct> findByEnabledTrueOrderByOrderIndexAsc();
}