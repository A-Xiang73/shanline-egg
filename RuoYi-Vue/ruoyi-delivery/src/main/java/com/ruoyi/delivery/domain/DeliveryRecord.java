package com.ruoyi.delivery.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.apache.ibatis.type.Alias;

/**
 * 配送流水记录表 sl_delivery_record
 */
@Alias("DeliveryRecord")
public class DeliveryRecord
{
    private Long id;
    private String sequenceNo;
    private Long deliveryPersonId;
    private Long merchantId;
    private String merchantName;
    private String paymentMethod;
    private String regionCode;
    private BigDecimal receivableAmount;
    private BigDecimal actualReceivedAmount;
    private BigDecimal actualWeight;
    private String note;
    private String detailJson;
    private LocalDate deliveryDate;
    private Integer settleStatus;
    private Long settleSummaryId;
    private Integer isDeleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSequenceNo() { return sequenceNo; }
    public void setSequenceNo(String sequenceNo) { this.sequenceNo = sequenceNo; }
    public Long getDeliveryPersonId() { return deliveryPersonId; }
    public void setDeliveryPersonId(Long deliveryPersonId) { this.deliveryPersonId = deliveryPersonId; }
    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }
    public String getMerchantName() { return merchantName; }
    public void setMerchantName(String merchantName) { this.merchantName = merchantName; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public String getRegionCode() { return regionCode; }
    public void setRegionCode(String regionCode) { this.regionCode = regionCode; }
    public BigDecimal getReceivableAmount() { return receivableAmount; }
    public void setReceivableAmount(BigDecimal receivableAmount) { this.receivableAmount = receivableAmount; }
    public BigDecimal getActualReceivedAmount() { return actualReceivedAmount; }
    public void setActualReceivedAmount(BigDecimal actualReceivedAmount) { this.actualReceivedAmount = actualReceivedAmount; }
    public BigDecimal getActualWeight() { return actualWeight; }
    public void setActualWeight(BigDecimal actualWeight) { this.actualWeight = actualWeight; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public String getDetailJson() { return detailJson; }
    public void setDetailJson(String detailJson) { this.detailJson = detailJson; }
    public LocalDate getDeliveryDate() { return deliveryDate; }
    public void setDeliveryDate(LocalDate deliveryDate) { this.deliveryDate = deliveryDate; }
    public Integer getSettleStatus() { return settleStatus; }
    public void setSettleStatus(Integer settleStatus) { this.settleStatus = settleStatus; }
    public Long getSettleSummaryId() { return settleSummaryId; }
    public void setSettleSummaryId(Long settleSummaryId) { this.settleSummaryId = settleSummaryId; }
    public Integer getIsDeleted() { return isDeleted; }
    public void setIsDeleted(Integer isDeleted) { this.isDeleted = isDeleted; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
