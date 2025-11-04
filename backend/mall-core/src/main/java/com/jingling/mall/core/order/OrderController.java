package com.jingling.mall.core.order;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 订单管理控制器
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    /**
     * 获取订单列表
     */
    @GetMapping
    public List<Order> getOrders() {
        return orderService.list();
    }
    
    /**
     * 根据ID获取订单详情
     */
    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderService.getById(id);
    }
    
    /**
     * 创建订单
     */
    @PostMapping
    public boolean createOrder(@RequestBody Order order) {
        return orderService.save(order);
    }
    
    /**
     * 更新订单
     */
    @PutMapping("/{id}")
    public boolean updateOrder(@PathVariable Long id, @RequestBody Order order) {
        order.setId(id);
        return orderService.updateById(order);
    }
    
    /**
     * 删除订单
     */
    @DeleteMapping("/{id}")
    public boolean deleteOrder(@PathVariable Long id) {
        return orderService.removeById(id);
    }
}