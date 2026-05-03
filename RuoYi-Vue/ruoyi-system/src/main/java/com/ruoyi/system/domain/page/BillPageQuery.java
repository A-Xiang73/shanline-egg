package com.ruoyi.system.domain.page;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.query.PageQuery;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;


public class BillPageQuery extends PageQuery {

    /**
     * 开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startTime;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endTime;

    /**
     * 开票人id
     */
    private Long invoiceUserId;

    /**
     * 客户id
     */
    private Long customerId;


    /**
     * 客户名称
     */
    private String customerName;

    /**
     * 0收单1退单
     */
    private Integer receiptType;

    private String regionCode;

    /**
     * 票据状态
     */
    private Set<Integer> statusSet;

    public Long getInvoiceUserId() {
        return invoiceUserId;
    }

    public void setInvoiceUserId(Long invoiceUserId) {
        this.invoiceUserId = invoiceUserId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Integer getReceiptType() {
        return receiptType;
    }

    public void setReceiptType(Integer receiptType) {
        this.receiptType = receiptType;
    }

    public LocalDate getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDate startTime) {
        this.startTime = startTime;
    }

    public LocalDate getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDate endTime) {
        this.endTime = endTime;
    }

    public Set<Integer> getStatusSet() {
        return statusSet;
    }

    public void setStatusSet(Set<Integer> statusSet) {
        this.statusSet = statusSet;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getRegionCode() {
        return regionCode;
    }

    public void setRegionCode(String regionCode) {
        this.regionCode = regionCode;
    }
}