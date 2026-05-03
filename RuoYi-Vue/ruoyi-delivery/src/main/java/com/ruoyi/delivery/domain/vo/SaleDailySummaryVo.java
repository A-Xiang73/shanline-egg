package com.ruoyi.delivery.domain.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SaleDailySummaryVo
{
    private Long id;
    private String regionCode;
    private LocalDateTime beginTime;
    private LocalDateTime endTime;
    private Integer deliveryCount;
    private BigDecimal receivableAmount;
    private BigDecimal actualReceivedAmount;
    private Integer ticketCount;
    private BigDecimal ticketAmount;
    private BigDecimal outWeight;
    private BigDecimal inWeight;
    private BigDecimal soldWeight;
    private BigDecimal weightError;
    private String remark;
    private LocalDateTime createTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRegionCode() { return regionCode; }
    public void setRegionCode(String regionCode) { this.regionCode = regionCode; }
    public LocalDateTime getBeginTime() { return beginTime; }
    public void setBeginTime(LocalDateTime beginTime) { this.beginTime = beginTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public Integer getDeliveryCount() { return deliveryCount; }
    public void setDeliveryCount(Integer deliveryCount) { this.deliveryCount = deliveryCount; }
    public BigDecimal getReceivableAmount() { return receivableAmount; }
    public void setReceivableAmount(BigDecimal receivableAmount) { this.receivableAmount = receivableAmount; }
    public BigDecimal getActualReceivedAmount() { return actualReceivedAmount; }
    public void setActualReceivedAmount(BigDecimal actualReceivedAmount) { this.actualReceivedAmount = actualReceivedAmount; }
    public Integer getTicketCount() { return ticketCount; }
    public void setTicketCount(Integer ticketCount) { this.ticketCount = ticketCount; }
    public BigDecimal getTicketAmount() { return ticketAmount; }
    public void setTicketAmount(BigDecimal ticketAmount) { this.ticketAmount = ticketAmount; }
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
}
