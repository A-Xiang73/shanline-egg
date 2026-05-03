package com.ruoyi.system.domain.query.req;

import java.math.BigDecimal;
import java.util.List;

/**
 * 仓库添加参数
 */
public class WarehouseAddReq {

    private String name;

    private Long managerId;

    private List<StockAddReq> stocks;

    private String remark;

    private BigDecimal cashAmount;

    private BigDecimal wechatAmount;

    private BigDecimal ticketAmount;

    /**
     * 票据数量
     */
    private Integer ticketCount;

    private Integer status;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getManagerId() {
        return managerId;
    }

    public void setManagerId(Long managerId) {
        this.managerId = managerId;
    }

    public List<StockAddReq> getStocks() {
        return stocks;
    }

    public void setStocks(List<StockAddReq> stocks) {
        this.stocks = stocks;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public BigDecimal getCashAmount() {
        return cashAmount;
    }

    public void setCashAmount(BigDecimal cashAmount) {
        this.cashAmount = cashAmount;
    }

    public BigDecimal getWechatAmount() {
        return wechatAmount;
    }

    public void setWechatAmount(BigDecimal wechatAmount) {
        this.wechatAmount = wechatAmount;
    }

    public BigDecimal getTicketAmount() {
        return ticketAmount;
    }

    public void setTicketAmount(BigDecimal ticketAmount) {
        this.ticketAmount = ticketAmount;
    }

    public Integer getTicketCount() {
        return ticketCount;
    }

    public void setTicketCount(Integer ticketCount) {
        this.ticketCount = ticketCount;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
