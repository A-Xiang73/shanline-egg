package com.ruoyi.system.domain.query;

import java.util.Set;

public class CustomerQueryParam {

    private Set<Long> ids;

    private String name;

    /**
     * 排序字段
     */
    private String orderColumn;
    /**
     * 排序方式
     */
    private String isAsc;

    /**
     * 地区码
     */
    private String regionCode;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Long> getIds() {
        return ids;
    }

    public void setIds(Set<Long> ids) {
        this.ids = ids;
    }

    public String getOrderColumn() {
        return orderColumn;
    }

    public void setOrderColumn(String orderColumn) {
        this.orderColumn = orderColumn;
    }

    public String getIsAsc() {
        return isAsc;
    }

    public void setIsAsc(String isAsc) {
        this.isAsc = isAsc;
    }

    public Set<Long> getUserIds() {
        return ids;
    }

    public void setUserIds(Set<Long> userIds) {
        this.ids = userIds;
    }

    public String getRegionCode() {
        return regionCode;
    }

    public void setRegionCode(String regionCode) {
        this.regionCode = regionCode;
    }
}
