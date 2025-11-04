package com.jingling.mall.core.member;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import static com.jingling.mall.core.member.table.MemberTableDef.MEMBER;

/**
 * 会员服务实现类
 */
@Service
public class MemberServiceImpl extends ServiceImpl<MemberMapper, Member> implements MemberService {
    
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    
    @Override
    public Member getByUsername(String username) {
        QueryWrapper query = QueryWrapper.create()
                .where(MEMBER.USERNAME.eq(username));
        return mapper.selectOneByQuery(query);
    }
    
    @Override
    public boolean existsByUsername(String username) {
        QueryWrapper query = QueryWrapper.create()
                .where(MEMBER.USERNAME.eq(username));
        return mapper.selectCountByQuery(query) > 0;
    }
    
    @Override
    public boolean existsByPhone(String phone) {
        QueryWrapper query = QueryWrapper.create()
                .where(MEMBER.PHONE.eq(phone));
        return mapper.selectCountByQuery(query) > 0;
    }
    
    @Override
    public boolean existsByEmail(String email) {
        QueryWrapper query = QueryWrapper.create()
                .where(MEMBER.EMAIL.eq(email));
        return mapper.selectCountByQuery(query) > 0;
    }
    
    @Override
    public boolean validatePassword(String username, String password) {
        Member member = getByUsername(username);
        if (member == null) {
            return false;
        }
        return passwordEncoder.matches(password, member.getPassword());
    }
}