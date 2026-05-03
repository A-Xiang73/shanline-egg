package com.ruoyi.delivery.mapper;

import java.util.List;
import com.ruoyi.delivery.domain.DeliveryRecord;

public interface DeliveryRecordMapper
{
    DeliveryRecord selectDeliveryRecordById(Long id);
    List<DeliveryRecord> selectDeliveryRecordList(DeliveryRecord deliveryRecord);
    List<DeliveryRecord> selectDeliveryRecordListBySummaryId(Long summaryId);
    int insertDeliveryRecord(DeliveryRecord deliveryRecord);
    int updateDeliveryRecord(DeliveryRecord deliveryRecord);
    int deleteDeliveryRecordById(Long id);
}
