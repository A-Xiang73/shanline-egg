package com.ruoyi.system.domain;

import java.math.BigDecimal;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 仓库账户对象 sl_warehouse_account
 *
 * @author ruoyi
 * @date 2026-01-18
 */
public class SlWarehouseAccount extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 账户id */
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /** 现金 */
    @Excel(name = "现金")
    private BigDecimal cashAmount;

    /** 微信 */
    @Excel(name = "微信")
    private BigDecimal wechatAmount;

    /** 票钱 */
    @Excel(name = "票钱")
    private BigDecimal ticketAmount;

    /** 票数 */
    @Excel(name = "票数")
    private Integer ticketCount;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setCashAmount(BigDecimal cashAmount)
    {
        this.cashAmount = cashAmount;
    }

    public BigDecimal getCashAmount()
    {
        return cashAmount;
    }

    public void setWechatAmount(BigDecimal wechatAmount)
    {
        this.wechatAmount = wechatAmount;
    }

    public BigDecimal getWechatAmount()
    {
        return wechatAmount;
    }

    public void setTicketAmount(BigDecimal ticketAmount)
    {
        this.ticketAmount = ticketAmount;
    }

    public BigDecimal getTicketAmount()
    {
        return ticketAmount;
    }

    public void setTicketCount(Integer ticketCount)
    {
        this.ticketCount = ticketCount;
    }

    public Integer getTicketCount()
    {
        return ticketCount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("cashAmount", getCashAmount())
                .append("wechatAmount", getWechatAmount())
                .append("ticketAmount", getTicketAmount())
                .append("ticketCount", getTicketCount())
                .toString();
    }
}
