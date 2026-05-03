package com.ruoyi.system.domain.query;

import java.util.Set;

public class BillRecordQueryParam {

    private Set<Long> userIds;

    /**
     * 交票状态
     */
    private Set<Integer> statusSet;

    public Set<Long> getUserIds() {
        return userIds;
    }

    public void setUserIds(Set<Long> userIds) {
        this.userIds = userIds;
    }

    public Set<Integer> getStatusSet() {
        return statusSet;
    }

    public void setStatusSet(Set<Integer> statusSet) {
        this.statusSet = statusSet;
    }
}
