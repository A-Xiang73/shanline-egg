package com.ruoyi.system.domain.vo;

import com.ruoyi.common.annotation.Excel;

import java.math.BigDecimal;

/**
 * @Description:顾客统计信息vo
 * @Author:
 * @Date: 2021-04-01
 **/
public class StatisticsCustomerDataVo {

    /**
     * 总消费金额
     */
    @Excel(name = "总消费金额",sort = 10)
    private BigDecimal totalMoney;

    /**
     * 未结算金额
     */
    @Excel(name = "未结算金额",sort = 11)
    private BigDecimal unsettledMoney;

    /**
     * 已结算金额
     */
    @Excel(name = "已结算金额",sort = 12)
    private BigDecimal settledMoney;

    /**
     * 总票数
     */
    @Excel(name = "总票数",sort = 13)
    private Integer totalTicket;

    /**
     * 未结算票数
     */
    @Excel(name = "未结算票数",sort = 14)
    private Integer unsettledTicket;

    /**
     * 已结算票数
     */
    @Excel(name = "已结算票数",sort = 15)
    private Integer settledTicket;

    public BigDecimal getTotalMoney() {
        return totalMoney;
    }

    public void setTotalMoney(BigDecimal totalMoney) {
        this.totalMoney = totalMoney;
    }

    public BigDecimal getUnsettledMoney() {
        return unsettledMoney;
    }

    public void setUnsettledMoney(BigDecimal unsettledMoney) {
        this.unsettledMoney = unsettledMoney;
    }

    public BigDecimal getSettledMoney() {
        return settledMoney;
    }

    public void setSettledMoney(BigDecimal settledMoney) {
        this.settledMoney = settledMoney;
    }

    public Integer getTotalTicket() {
        return totalTicket;
    }

    public void setTotalTicket(Integer totalTicket) {
        this.totalTicket = totalTicket;
    }

    public Integer getUnsettledTicket() {
        return unsettledTicket;
    }

    public void setUnsettledTicket(Integer unsettledTicket) {
        this.unsettledTicket = unsettledTicket;
    }

    public Integer getSettledTicket() {
        return settledTicket;
    }

    public void setSettledTicket(Integer settledTicket) {
        this.settledTicket = settledTicket;
    }
}
