package com.ruoyi.delivery.domain.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import com.ruoyi.delivery.domain.DeliveryRecordItem;

public class DeliveryRecordCreateDto
{
    private Long merchantId;

    @NotBlank(message = "商家名称不能为空")
    private String merchantName;

    @NotBlank(message = "支付方式不能为空")
    private String paymentMethod;

    @NotNull(message = "应收金额不能为空")
    private BigDecimal receivableAmount;

    @NotNull(message = "实收金额不能为空")
    private BigDecimal actualReceivedAmount;

    @NotNull(message = "实际重量不能为空")
    private BigDecimal actualWeight;

    private String note;

    @NotNull(message = "配送日期不能为空")
    private LocalDate deliveryDate;

    @Valid
    @NotNull(message = "配送明细不能为空")
    private List<DeliveryRecordItem> detailList;

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }
    public String getMerchantName() { return merchantName; }
    public void setMerchantName(String merchantName) { this.merchantName = merchantName; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public BigDecimal getReceivableAmount() { return receivableAmount; }
    public void setReceivableAmount(BigDecimal receivableAmount) { this.receivableAmount = receivableAmount; }
    public BigDecimal getActualReceivedAmount() { return actualReceivedAmount; }
    public void setActualReceivedAmount(BigDecimal actualReceivedAmount) { this.actualReceivedAmount = actualReceivedAmount; }
    public BigDecimal getActualWeight() { return actualWeight; }
    public void setActualWeight(BigDecimal actualWeight) { this.actualWeight = actualWeight; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public LocalDate getDeliveryDate() { return deliveryDate; }
    public void setDeliveryDate(LocalDate deliveryDate) { this.deliveryDate = deliveryDate; }
    public List<DeliveryRecordItem> getDetailList() { return detailList; }
    public void setDetailList(List<DeliveryRecordItem> detailList) { this.detailList = detailList; }
}
