package com.jingling.mall.core.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 会员管理控制器
 */
@RestController
@RequestMapping("/api/members")
public class MemberController {
    
    @Autowired
    private MemberService memberService;
    
    /**
     * 获取会员列表
     */
    @GetMapping
    public List<Member> getMembers() {
        return memberService.list();
    }
    
    /**
     * 根据ID获取会员详情
     */
    @GetMapping("/{id}")
    public Member getMemberById(@PathVariable Long id) {
        return memberService.getById(id);
    }
    
    /**
     * 创建会员
     */
    @PostMapping
    public boolean createMember(@RequestBody Member member) {
        return memberService.save(member);
    }
    
    /**
     * 更新会员
     */
    @PutMapping("/{id}")
    public boolean updateMember(@PathVariable Long id, @RequestBody Member member) {
        member.setId(id);
        return memberService.updateById(member);
    }
    
    /**
     * 删除会员
     */
    @DeleteMapping("/{id}")
    public boolean deleteMember(@PathVariable Long id) {
        return memberService.removeById(id);
    }
}