package com.ruoyi.system.domain.vo;

import java.math.BigDecimal;


public class SlReceiptBillStatisticsVo {

    /**
     * 金额
     */
    private BigDecimal amount;

    /**
     * 票数
     */
    private Integer count;

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
}
