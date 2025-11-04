package com.jingling.mall.core.promotion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 营销活动控制器
 */
@RestController
@RequestMapping("/api/promotions")
public class PromotionController {
    
    @Autowired
    private PromotionService promotionService;
    
    /**
     * 获取营销活动列表
     */
    @GetMapping
    public List<Promotion> getPromotions() {
        return promotionService.list();
    }
    
    /**
     * 根据ID获取营销活动详情
     */
    @GetMapping("/{id}")
    public Promotion getPromotionById(@PathVariable Long id) {
        return promotionService.getById(id);
    }
    
    /**
     * 创建营销活动
     */
    @PostMapping
    public boolean createPromotion(@RequestBody Promotion promotion) {
        return promotionService.save(promotion);
    }
    
    /**
     * 更新营销活动
     */
    @PutMapping("/{id}")
    public boolean updatePromotion(@PathVariable Long id, @RequestBody Promotion promotion) {
        promotion.setId(id);
        return promotionService.updateById(promotion);
    }
    
    /**
     * 删除营销活动
     */
    @DeleteMapping("/{id}")
    public boolean deletePromotion(@PathVariable Long id) {
        return promotionService.removeById(id);
    }
}