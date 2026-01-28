package com.silvercare.service.service;

import com.silvercare.service.entity.QuickAccess;
import com.silvercare.service.repository.QuickAccessRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuickAccessService {
    private final QuickAccessRepository quickAccessRepository;
    
    public List<QuickAccess> getAllEnabledQuickAccesses() {
        return quickAccessRepository.findByEnabledTrueOrderByOrderIndexAsc();
    }
}