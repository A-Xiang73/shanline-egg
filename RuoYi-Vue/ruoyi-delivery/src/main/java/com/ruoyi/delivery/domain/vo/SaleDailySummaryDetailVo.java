package com.ruoyi.delivery.domain.vo;

import java.util.List;

public class SaleDailySummaryDetailVo
{
    private SaleDailySummaryVo summary;
    private List<DeliveryRecordVo> records;

    public SaleDailySummaryVo getSummary() { return summary; }
    public void setSummary(SaleDailySummaryVo summary) { this.summary = summary; }
    public List<DeliveryRecordVo> getRecords() { return records; }
    public void setRecords(List<DeliveryRecordVo> records) { this.records = records; }
}
