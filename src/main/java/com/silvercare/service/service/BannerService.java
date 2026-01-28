package com.silvercare.service.service;

import com.silvercare.service.entity.Banner;
import com.silvercare.service.repository.BannerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BannerService {
    private final BannerRepository bannerRepository;
    
    public List<Banner> getAllEnabledBanners() {
        return bannerRepository.findByEnabledTrueOrderByOrderIndexAsc();
    }
}