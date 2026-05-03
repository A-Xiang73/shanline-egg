package com.ruoyi.delivery.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.apache.ibatis.type.Alias;

@Alias("SaleDailySummary")
public class SaleDailySummary
{
    private Long id;
    private LocalDateTime day;
    private LocalDateTime beginTime;
    private LocalDateTime endTime;
    private String userName;
    private Long userId;
    private String regionCode;
    private BigDecimal wechatAmount;
    private BigDecimal cashAmount;
    private BigDecimal ticketAmount;
    private Integer ticketCount;
    private BigDecimal outWeight;
    private BigDecimal inWeight;
    private BigDecimal soldWeight;
    private BigDecimal weightError;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer deleted;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getDay() { return day; }
    public void setDay(LocalDateTime day) { this.day = day; }
    public LocalDateTime getBeginTime() { return beginTime; }
    public void setBeginTime(LocalDateTime beginTime) { this.beginTime = beginTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getRegionCode() { return regionCode; }
    public void setRegionCode(String regionCode) { this.regionCode = regionCode; }
    public BigDecimal getWechatAmount() { return wechatAmount; }
    public void setWechatAmount(BigDecimal wechatAmount) { this.wechatAmount = wechatAmount; }
    public BigDecimal getCashAmount() { return cashAmount; }
    public void setCashAmount(BigDecimal cashAmount) { this.cashAmount = cashAmount; }
    public BigDecimal getTicketAmount() { return ticketAmount; }
    public void setTicketAmount(BigDecimal ticketAmount) { this.ticketAmount = ticketAmount; }
    public Integer getTicketCount() { return ticketCount; }
    public void setTicketCount(Integer ticketCount) { this.ticketCount = ticketCount; }
    public BigDecimal getOutWeight() { return outWeight; }
    public void setOutWeight(BigDecimal outWeight) { this.outWeight = outWeight; }
    public BigDecimal getInWeight() { return inWeight; }
    public void setInWeight(BigDecimal inWeight) { this.inWeight = inWeight; }
    public BigDecimal getSoldWeight() { return soldWeight; }
    public void setSoldWeight(BigDecimal soldWeight) { this.soldWeight = soldWeight; }
    public BigDecimal getWeightError() { return weightError; }
    public void setWeightError(BigDecimal weightError) { this.weightError = weightError; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
    public Integer getDeleted() { return deleted; }
    public void setDeleted(Integer deleted) { this.deleted = deleted; }
}
