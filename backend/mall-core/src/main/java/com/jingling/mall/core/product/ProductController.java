package com.jingling.mall.core.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 商品管理控制器
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {
    
    @Autowired
    private ProductService productService;
    
    /**
     * 获取商品列表
     */
    @GetMapping
    public List<Product> getProducts() {
        return productService.list();
    }
    
    /**
     * 根据ID获取商品详情
     */
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getById(id);
    }
    
    /**
     * 创建商品
     */
    @PostMapping
    public boolean createProduct(@RequestBody Product product) {
        return productService.save(product);
    }
    
    /**
     * 更新商品
     */
    @PutMapping("/{id}")
    public boolean updateProduct(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        return productService.updateById(product);
    }
    
    /**
     * 删除商品
     */
    @DeleteMapping("/{id}")
    public boolean deleteProduct(@PathVariable Long id) {
        return productService.removeById(id);
    }
}