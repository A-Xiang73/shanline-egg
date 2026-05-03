package com.ruoyi.delivery.domain.vo;

public class DeliverySettleVo
{
    private Long summaryId;
    private String summaryNo;
    private Integer settledCount;

    public Long getSummaryId() { return summaryId; }
    public void setSummaryId(Long summaryId) { this.summaryId = summaryId; }
    public String getSummaryNo() { return summaryNo; }
    public void setSummaryNo(String summaryNo) { this.summaryNo = summaryNo; }
    public Integer getSettledCount() { return settledCount; }
    public void setSettledCount(Integer settledCount) { this.settledCount = settledCount; }
}
