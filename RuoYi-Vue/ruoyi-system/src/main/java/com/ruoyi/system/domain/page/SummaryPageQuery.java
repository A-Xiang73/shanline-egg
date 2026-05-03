package com.ruoyi.system.domain.page;

import com.ruoyi.common.query.PageQuery;

public class SummaryPageQuery extends PageQuery {

    private String startTime;

    private String endTime;

    private String nickName;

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

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String userName) {
        this.nickName = userName;
    }
}
