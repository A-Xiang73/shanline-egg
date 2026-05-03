package com.ruoyi.system.domain.query;

import java.util.Set;

public class UserQueryParam {

    private String nickName;

    private Set<Long> ids;

    public Set<Long> getUserIds() {
        return ids;
    }

    public void setUserIds(Set<Long> userIds) {
        this.ids = userIds;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String userName) {
        this.nickName = userName;
    }
}
