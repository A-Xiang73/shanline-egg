package com.ruoyi.system.domain.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public class BillGroupVo {

    private String customerId;

    private String customerName;

    /**
     * 票数
     */
    private Integer ticketCount;

    /**
     * 金额
     */
    private BigDecimal totalAmount;
    /**
     * 票数
     */
    private Integer settledCount;

    /**
     * 已经结算金额
     */
    private BigDecimal settledAmount;

    /**
     * 时间范围
     * */
    private Date startTime;

    private Date endTime;

    private List<SlReceiptBillVo> receiptBillVos;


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

    public Integer getTicketCount() {
        return ticketCount;
    }

    public void setTicketCount(Integer ticketCount) {
        this.ticketCount = ticketCount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public List<SlReceiptBillVo> getReceiptBillVos() {
        return receiptBillVos;
    }

    public void setReceiptBillVos(List<SlReceiptBillVo> receiptBillVos) {
        this.receiptBillVos = receiptBillVos;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public BigDecimal getSettledAmount() {
        return settledAmount;
    }

    public void setSettledAmount(BigDecimal settledAmount) {
        this.settledAmount = settledAmount;
    }

    public Integer getSettledCount() {
        return settledCount;
    }

    public void setSettledCount(Integer settledCount) {
        this.settledCount = settledCount;
    }
}
