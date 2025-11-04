package com.jingling.mall.core.cart;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

import static com.jingling.mall.core.cart.table.CartTableDef.CART;

@Service
public class CartServiceImpl extends ServiceImpl<CartMapper, Cart> implements CartService {

    @Autowired
    private CartMapper cartMapper;

    @Override
    public boolean addProductToCart(Long memberId, Long productId, Integer quantity) {
        // 检查购物车中是否已存在该商品
        QueryWrapper queryWrapper = QueryWrapper.create()
                .where(CART.MEMBER_ID.eq(memberId))
                .and(CART.PRODUCT_ID.eq(productId));
        
        Cart existingCart = cartMapper.selectOneByQuery(queryWrapper);
        
        if (existingCart != null) {
            // 如果已存在，更新数量
            existingCart.setQuantity(existingCart.getQuantity() + quantity);
            existingCart.setUpdatedAt(new Date());
            return cartMapper.update(existingCart) > 0;
        } else {
            // 如果不存在，添加新记录
            Cart cart = new Cart();
            cart.setMemberId(memberId);
            cart.setProductId(productId);
            cart.setQuantity(quantity);
            cart.setCreatedAt(new Date());
            cart.setUpdatedAt(new Date());
            return cartMapper.insert(cart) > 0;
        }
    }

    @Override
    public boolean updateProductQuantity(Long memberId, Long productId, Integer quantity) {
        QueryWrapper queryWrapper = QueryWrapper.create()
                .where(CART.MEMBER_ID.eq(memberId))
                .and(CART.PRODUCT_ID.eq(productId));
        
        Cart existingCart = cartMapper.selectOneByQuery(queryWrapper);
        
        if (existingCart != null) {
            existingCart.setQuantity(quantity);
            existingCart.setUpdatedAt(new Date());
            return cartMapper.update(existingCart) > 0;
        }
        
        return false;
    }

    @Override
    public boolean removeProductFromCart(Long memberId, Long productId) {
        QueryWrapper queryWrapper = QueryWrapper.create()
                .where(CART.MEMBER_ID.eq(memberId))
                .and(CART.PRODUCT_ID.eq(productId));
        
        return cartMapper.deleteByQuery(queryWrapper) > 0;
    }

    @Override
    public List<Cart> getCartListByMemberId(Long memberId) {
        QueryWrapper queryWrapper = QueryWrapper.create()
                .where(CART.MEMBER_ID.eq(memberId));
        
        return cartMapper.selectListByQuery(queryWrapper);
    }

    @Override
    public boolean clearCartByMemberId(Long memberId) {
        QueryWrapper queryWrapper = QueryWrapper.create()
                .where(CART.MEMBER_ID.eq(memberId));
        
        return cartMapper.deleteByQuery(queryWrapper) > 0;
    }

    @Override
    public int getCartProductCount(Long memberId) {
        QueryWrapper queryWrapper = QueryWrapper.create()
                .where(CART.MEMBER_ID.eq(memberId));
        
        return (int) cartMapper.selectCountByQuery(queryWrapper);
    }
}