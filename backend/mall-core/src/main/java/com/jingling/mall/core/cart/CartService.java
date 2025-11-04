package com.jingling.mall.core.cart;

import com.mybatisflex.core.paginate.Page;
import java.util.List;

public interface CartService {

    /**
     * 添加商品到购物车
     */
    boolean addProductToCart(Long memberId, Long productId, Integer quantity);

    /**
     * 更新购物车商品数量
     */
    boolean updateProductQuantity(Long memberId, Long productId, Integer quantity);

    /**
     * 从购物车中移除商品
     */
    boolean removeProductFromCart(Long memberId, Long productId);

    /**
     * 获取用户购物车列表
     */
    List<Cart> getCartListByMemberId(Long memberId);

    /**
     * 清空用户购物车
     */
    boolean clearCartByMemberId(Long memberId);

    /**
     * 获取购物车商品数量
     */
    int getCartProductCount(Long memberId);
}