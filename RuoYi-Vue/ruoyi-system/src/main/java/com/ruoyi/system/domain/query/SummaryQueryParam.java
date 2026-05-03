package com.ruoyi.system.domain.query;

import java.util.Set;

public class SummaryQueryParam {

    /**
     * 统计开始时间
     */
    private String startTime;
    /**
     * 统计结束时间
     */
    private String endTime;

    /**
     * 负责人ids
     */
    private Set<Long> userIds;

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public Set<Long> getUserIds() {
        return userIds;
    }

    public void setUserIds(Set<Long> userIds) {
        this.userIds = userIds;
    }
}
