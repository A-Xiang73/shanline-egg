package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 sl_sale_daily_summary
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
public class SlSaleDailySummary extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 记录id */
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /** 日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date day;

    /** 用户名称 */
    @Excel(name = "负责人名称")
    private String userName;

    /** 用户名称 */
    @Excel(name = "负责人Id")
    private Long userId;

    /** 微信金额 */
    @Excel(name = "微信金额")
    private BigDecimal wechatAmount;

    /** 现金金额 */
    @Excel(name = "现金金额")
    private BigDecimal cashAmount;

    @Excel(name = "票数")
    private Integer ticketCount;

    /** 票金额 */
    @Excel(name = "票金额")
    private BigDecimal ticketAmount;

    /** 出库重量 */
    @Excel(name = "出库重量")
    private BigDecimal outWeight;

    /** 入库重量 */
    @Excel(name = "入库重量")
    private BigDecimal inWeight;

    /** 卖出重量 */
    @Excel(name = "卖出重量")
    private BigDecimal soldWeight;

    /** 误差 */
    @Excel(name = "误差")
    private BigDecimal weightError;

    /** 逻辑删除 */
    private Long deleted;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    /**计算误差数据方法 误差=出库-入库-卖出*/
    public void calculateWeightError() {
        if (this.weightError == null) {
            this.weightError = this.outWeight.subtract(this.inWeight).subtract(this.soldWeight);
        }
    }


    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setDay(Date day) 
    {
        this.day = day;
    }

    public Date getDay() 
    {
        return day;
    }

    public void setWechatAmount(BigDecimal wechatAmount) 
    {
        this.wechatAmount = wechatAmount;
    }

    public BigDecimal getWechatAmount() 
    {
        return wechatAmount;
    }

    public void setCashAmount(BigDecimal cashAmount) 
    {
        this.cashAmount = cashAmount;
    }

    public BigDecimal getCashAmount() 
    {
        return cashAmount;
    }

    public void setTicketAmount(BigDecimal ticketAmount) 
    {
        this.ticketAmount = ticketAmount;
    }

    public BigDecimal getTicketAmount() 
    {
        return ticketAmount;
    }

    public void setOutWeight(BigDecimal outWeight) 
    {
        this.outWeight = outWeight;
    }

    public BigDecimal getOutWeight() 
    {
        return outWeight;
    }

    public void setInWeight(BigDecimal inWeight) 
    {
        this.inWeight = inWeight;
    }

    public BigDecimal getInWeight() 
    {
        return inWeight;
    }

    public void setSoldWeight(BigDecimal soldWeight) 
    {
        this.soldWeight = soldWeight;
    }

    public BigDecimal getSoldWeight() 
    {
        return soldWeight;
    }

    public void setWeightError(BigDecimal weightError) 
    {
        this.weightError = weightError;
    }

    public BigDecimal getWeightError() 
    {
        return weightError;
    }

    public void setDeleted(Long deleted) 
    {
        this.deleted = deleted;
    }

    public Long getDeleted() 
    {
        return deleted;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("day", getDay())
            .append("wechatAmount", getWechatAmount())
            .append("cashAmount", getCashAmount())
            .append("ticketAmount", getTicketAmount())
            .append("outWeight", getOutWeight())
            .append("inWeight", getInWeight())
            .append("soldWeight", getSoldWeight())
            .append("weightError", getWeightError())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("deleted", getDeleted())
            .toString();
    }

    public Integer getTicketCount() {
        return ticketCount;
    }

    public void setTicketCount(Integer ticketCount) {
        this.ticketCount = ticketCount;
    }

    @Override
    public String getRemark() {
        return remark;
    }

    @Override
    public void setRemark(String remark) {
        this.remark = remark;
    }
}
