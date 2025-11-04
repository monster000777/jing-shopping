package com.jingling.mall.core.member;

import com.mybatisflex.core.service.IService;

/**
 * 会员服务接口
 */
public interface MemberService extends IService<Member> {
    
    /**
     * 根据用户名查询会员
     */
    Member getByUsername(String username);
    
    /**
     * 检查用户名是否存在
     */
    boolean existsByUsername(String username);
    
    /**
     * 检查手机号是否存在
     */
    boolean existsByPhone(String phone);
    
    /**
     * 检查邮箱是否存在
     */
    boolean existsByEmail(String email);
    
    /**
     * 验证用户密码
     */
    boolean validatePassword(String username, String password);
}