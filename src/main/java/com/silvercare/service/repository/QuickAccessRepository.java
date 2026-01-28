package com.silvercare.service.repository;

import com.silvercare.service.entity.QuickAccess;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuickAccessRepository extends JpaRepository<QuickAccess, Long> {
    List<QuickAccess> findByEnabledTrueOrderByOrderIndexAsc();
}