package com.ruoyi.system.domain.vo;

import com.ruoyi.common.annotation.Excel;

import java.math.BigDecimal;

/**
 * @Description:顾客统计信息vo
 * @Author:
 * @Date: 2021-04-01
 **/
public class StatisticsCustomerVo extends  StatisticsCustomerDataVo{
    /**
     * 顾客id
     */
    @Excel(name = "顾客id",sort =0)
    private String customerId;

    /**
     * 顾客名称
     */
    @Excel(name = "顾客名称",sort =1,width = 20)
    private String customerName;

    /**
     * 顾客状态
     */
    private String status;

    /**
     * 顾客状态
     */
    private String statusName;
    /**
     * 地区
     */
    @Excel(name = "地区",sort =2)
    private String regionName;

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    public String getRegionName() {
        return regionName;
    }

    public void setRegionName(String regionName) {
        this.regionName = regionName;
    }
}
