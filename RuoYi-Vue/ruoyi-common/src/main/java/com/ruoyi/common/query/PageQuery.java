package com.ruoyi.common.query;

import com.ruoyi.common.utils.StringUtils;

public class PageQuery {
    /** 当前页码 */
    private Integer pageNum = 1;

    /** 页面大小 */
    private Integer pageSize = 10;

    /** 排序列 */
    private String orderByColumn;

    /** 排序的方向desc或者asc */
    private String isAsc = "asc";

    /** 搜索值 */
    private String searchValue;

    private Integer offset;

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getOrderByColumn() {
        return orderByColumn;
    }

    public void setOrderByColumn(String orderByColumn) {
        this.orderByColumn = orderByColumn;
    }

    public String getIsAsc() {
        return isAsc;
    }

    public void setIsAsc(String isAsc) {
        if (StringUtils.isNotEmpty(isAsc)) {
            this.isAsc = isAsc;
        }
    }

    public String getSearchValue() {
        return searchValue;
    }

    public void setSearchValue(String searchValue) {
        this.searchValue = searchValue;
    }

    /** 计算偏移量 */
    public Integer getOffset() {
        this.offset = (pageNum - 1) * pageSize;
        return offset;
    }

    public PageQuery() {
        getOffset();
    }

    public PageQuery(Integer pageNum, Integer pageSize, String orderByColumn, String isAsc, String searchValue, Integer offset) {
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.orderByColumn = orderByColumn;
        this.isAsc = isAsc;
        this.searchValue = searchValue;
        this.offset = offset;
        getOffset();
    }
}
