package com.jingling.mall.core.member.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

/**
 * 会员表定义
 */
public class MemberTableDef extends TableDef {
    
    public static final MemberTableDef MEMBER = new MemberTableDef();
    
    public final QueryColumn ID = new QueryColumn(this, "id");
    public final QueryColumn USERNAME = new QueryColumn(this, "username");
    public final QueryColumn PASSWORD = new QueryColumn(this, "password");
    public final QueryColumn NICKNAME = new QueryColumn(this, "nickname");
    public final QueryColumn PHONE = new QueryColumn(this, "phone");
    public final QueryColumn EMAIL = new QueryColumn(this, "email");
    public final QueryColumn AVATAR = new QueryColumn(this, "avatar");
    public final QueryColumn GENDER = new QueryColumn(this, "gender");
    public final QueryColumn BIRTHDAY = new QueryColumn(this, "birthday");
    public final QueryColumn LEVEL = new QueryColumn(this, "level");
    public final QueryColumn POINTS = new QueryColumn(this, "points");
    public final QueryColumn BALANCE = new QueryColumn(this, "balance");
    public final QueryColumn STATUS = new QueryColumn(this, "status");
    public final QueryColumn LAST_LOGIN_TIME = new QueryColumn(this, "last_login_time");
    public final QueryColumn LAST_LOGIN_IP = new QueryColumn(this, "last_login_ip");
    public final QueryColumn CREATED_AT = new QueryColumn(this, "created_at");
    public final QueryColumn UPDATED_AT = new QueryColumn(this, "updated_at");
    
    public MemberTableDef() {
        super("com.jingling.mall.core.member", "member");
    }
}