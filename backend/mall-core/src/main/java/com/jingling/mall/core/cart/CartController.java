package com.jingling.mall.core.cart;

import com.jingling.mall.core.product.Product;
import com.jingling.mall.core.product.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/carts")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductService productService;

    /**
     * 添加商品到购物车
     */
    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addProductToCart(
            @RequestParam Long memberId,
            @RequestParam Long productId,
            @RequestParam Integer quantity) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            boolean result = cartService.addProductToCart(memberId, productId, quantity);
            response.put("success", result);
            response.put("message", result ? "商品已添加到购物车" : "添加到购物车失败");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "添加到购物车失败: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    /**
     * 更新购物车商品数量
     */
    @PutMapping("/update")
    public ResponseEntity<Map<String, Object>> updateProductQuantity(
            @RequestParam Long memberId,
            @RequestParam Long productId,
            @RequestParam Integer quantity) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            boolean result = cartService.updateProductQuantity(memberId, productId, quantity);
            response.put("success", result);
            response.put("message", result ? "购物车商品数量已更新" : "更新购物车商品数量失败");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "更新购物车商品数量失败: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    /**
     * 从购物车中移除商品
     */
    @DeleteMapping("/remove")
    public ResponseEntity<Map<String, Object>> removeProductFromCart(
            @RequestParam Long memberId,
            @RequestParam Long productId) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            boolean result = cartService.removeProductFromCart(memberId, productId);
            response.put("success", result);
            response.put("message", result ? "商品已从购物车移除" : "从购物车移除商品失败");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "从购物车移除商品失败: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    /**
     * 获取用户购物车列表
     */
    @GetMapping("/list")
    public ResponseEntity<Map<String, Object>> getCartList(@RequestParam Long memberId) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<Cart> cartList = cartService.getCartListByMemberId(memberId);
            
            // 获取商品详细信息
            List<Map<String, Object>> cartDetails = new ArrayList<>();
            for (Cart cart : cartList) {
                Map<String, Object> cartItem = new HashMap<>();
                cartItem.put("cart", cart);
                
                // 获取商品信息
                Product product = productService.getById(cart.getProductId());
                cartItem.put("product", product);
                
                cartDetails.add(cartItem);
            }
            
            response.put("success", true);
            response.put("data", cartDetails);
            response.put("message", "获取购物车列表成功");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "获取购物车列表失败: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    /**
     * 清空用户购物车
     */
    @DeleteMapping("/clear")
    public ResponseEntity<Map<String, Object>> clearCart(@RequestParam Long memberId) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            boolean result = cartService.clearCartByMemberId(memberId);
            response.put("success", result);
            response.put("message", result ? "购物车已清空" : "清空购物车失败");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "清空购物车失败: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    /**
     * 获取用户购物车商品数量
     */
    @GetMapping("/count")
    public ResponseEntity<Map<String, Object>> getCartProductCount(@RequestParam Long memberId) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            int count = cartService.getCartProductCount(memberId);
            response.put("success", true);
            response.put("data", count);
            response.put("message", "获取购物车商品数量成功");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "获取购物车商品数量失败: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}