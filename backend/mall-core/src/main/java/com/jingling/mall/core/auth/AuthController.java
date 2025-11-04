package com.jingling.mall.core.auth;

import com.jingling.mall.core.member.Member;
import com.jingling.mall.core.member.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

/**
 * 认证控制器
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @Autowired
    private MemberService memberService;
    
    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequest loginRequest) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 验证用户登录
            Member member = authService.authenticate(loginRequest.getUsername(), loginRequest.getPassword());
            
            if (member != null) {
                // 生成JWT令牌
                String token = authService.generateToken(member);
                
                // 构建data对象
                Map<String, Object> data = new HashMap<>();
                data.put("token", token);
                data.put("user", member);
                
                result.put("success", true);
                result.put("message", "登录成功");
                result.put("data", data);
            } else {
                result.put("success", false);
                result.put("message", "用户名或密码错误");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "登录失败：" + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody RegisterRequest registerRequest) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 检查用户名是否已存在
            if (memberService.existsByUsername(registerRequest.getUsername())) {
                result.put("success", false);
                result.put("message", "用户名已存在");
                return result;
            }
            
            // 检查手机号是否已存在（只有当提供了手机号时才检查）
            if (registerRequest.getPhone() != null && !registerRequest.getPhone().trim().isEmpty()) {
                if (memberService.existsByPhone(registerRequest.getPhone())) {
                    result.put("success", false);
                    result.put("message", "手机号已存在");
                    return result;
                }
            }
            
            // 检查邮箱是否已存在（只有当提供了邮箱时才检查）
            if (registerRequest.getEmail() != null && !registerRequest.getEmail().trim().isEmpty()) {
                if (memberService.existsByEmail(registerRequest.getEmail())) {
                    result.put("success", false);
                    result.put("message", "邮箱已存在");
                    return result;
                }
            }
            
            // 创建新用户
            Member member = new Member();
            member.setUsername(registerRequest.getUsername());
            member.setPassword(authService.encodePassword(registerRequest.getPassword()));
            member.setNickname(registerRequest.getNickname());
            member.setPhone(registerRequest.getPhone());
            member.setEmail(registerRequest.getEmail());
            member.setStatus(1); // 正常状态
            member.setLevel(1); // 默认等级
            member.setPoints(0); // 初始积分
            
            boolean success = memberService.save(member);
            
            if (success) {
                // 构建data对象
                Map<String, Object> data = new HashMap<>();
                data.put("id", member.getId());
                data.put("username", member.getUsername());
                
                result.put("success", true);
                result.put("message", "注册成功");
                result.put("data", data);
            } else {
                result.put("success", false);
                result.put("message", "注册失败");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "注册失败：" + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 验证令牌
     */
    @PostMapping("/verify")
    public Map<String, Object> verifyToken(@RequestHeader("Authorization") String token) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            if (token != null && token.startsWith("Bearer ")) {
                token = token.substring(7);
            }
            
            if (authService.validateToken(token)) {
                String username = authService.getUsernameFromToken(token);
                Member member = memberService.getByUsername(username);
                
                result.put("success", true);
                result.put("user", member);
            } else {
                result.put("success", false);
                result.put("message", "令牌无效或已过期");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "令牌验证失败：" + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 登录请求体
     */
    public static class LoginRequest {
        private String username;
        private String password;
        
        // Getters and Setters
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
    
    /**
     * 注册请求体
     */
    public static class RegisterRequest {
        private String username;
        private String password;
        private String nickname;
        private String phone;
        private String email;
        
        // Getters and Setters
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getNickname() { return nickname; }
        public void setNickname(String nickname) { this.nickname = nickname; }
        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }
}