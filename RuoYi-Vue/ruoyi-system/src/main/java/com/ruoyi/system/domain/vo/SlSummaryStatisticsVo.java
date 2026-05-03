package com.ruoyi.system.domain.vo;

import java.math.BigDecimal;

public class SlSummaryStatisticsVo {

    /**
     * 总收益=现金+微信+票钱
     */
    private BigDecimal totalIncome;

    /**
     * 可使用的收益=现金+微信
     */
    private BigDecimal usableIncome;

    /**
     * 票钱
     */
    private Integer ticketCount;

    /**
     * 票钱
     */
    private Integer ticketAmount;

    public BigDecimal getTotalIncome() {
        return totalIncome;
    }

    public void setTotalIncome(BigDecimal totalIncome) {
        this.totalIncome = totalIncome;
    }

    public BigDecimal getUsableIncome() {
        return usableIncome;
    }

    public void setUsableIncome(BigDecimal usableIncome) {
        this.usableIncome = usableIncome;
    }

    public Integer getTicketAmount() {
        return ticketAmount;
    }

    public void setTicketAmount(Integer ticketAmount) {
        this.ticketAmount = ticketAmount;
    }

    public Integer getTicketCount() {
        return ticketCount;
    }

    public void setTicketCount(Integer ticketCount) {
        this.ticketCount = ticketCount;
    }
}
