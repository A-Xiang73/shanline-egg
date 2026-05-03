package com.ruoyi.system.domain.query.req;

import com.ruoyi.common.query.PageQuery;

public class BasePageQuery extends PageQuery {

    /**
     * 排序字段
     */
    private String orderColumn;
    /**
     * 排序方式
     */
    private String isAsc;

    /**
     * 顾客名称
     */
    private String name;

    /**
     * 地区
     */
    private String regionCode;

    public String getOrderColumn() {
        return orderColumn;
    }

    public void setOrderColumn(String orderColumn) {
        this.orderColumn = orderColumn;
    }

    @Override
    public String getIsAsc() {
        return isAsc;
    }

    @Override
    public void setIsAsc(String isAsc) {
        this.isAsc = isAsc;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegionCode() {
        return regionCode;
    }

    public void setRegionCode(String regionCode) {
        this.regionCode = regionCode;
    }
}
