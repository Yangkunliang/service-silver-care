package com.silvercare.service.controller;

import com.silvercare.service.entity.Banner;
import com.silvercare.service.entity.QuickAccess;
import com.silvercare.service.entity.HotProduct;
import com.silvercare.service.entity.CategoryProduct;
import com.silvercare.service.service.BannerService;
import com.silvercare.service.service.QuickAccessService;
import com.silvercare.service.service.HotProductService;
import com.silvercare.service.service.CategoryProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/config")
@RequiredArgsConstructor
public class ConfigController {
    private final BannerService bannerService;
    private final QuickAccessService quickAccessService;
    private final HotProductService hotProductService;
    private final CategoryProductService categoryProductService;
    
    @GetMapping("/banners")
    public List<Banner> getBanners() {
        return bannerService.getAllEnabledBanners();
    }
    
    @GetMapping("/quick-access")
    public List<QuickAccess> getQuickAccess() {
        return quickAccessService.getAllEnabledQuickAccesses();
    }
    
    @GetMapping("/hot-products")
    public List<HotProduct> getHotProducts() {
        return hotProductService.getAllEnabledHotProducts();
    }
    
    @GetMapping("/category-products")
    public List<CategoryProduct> getCategoryProducts() {
        return categoryProductService.getAllEnabledCategoryProducts();
    }
    
    @GetMapping("/hot-product/{id}")
    public HotProduct getHotProductById(@PathVariable Long id) {
        return hotProductService.getHotProductById(id);
    }
}