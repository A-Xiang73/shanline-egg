package com.ruoyi.delivery.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.delivery.domain.DeliveryRecord;
import com.ruoyi.delivery.domain.vo.DeliveryRecordVo;
import com.ruoyi.delivery.domain.vo.SaleDailySummaryDetailVo;
import com.ruoyi.delivery.domain.vo.SaleDailySummaryVo;
import com.ruoyi.delivery.mapper.DeliveryRecordMapper;
import com.ruoyi.delivery.mapper.SaleDailySummaryMapper;
import com.ruoyi.delivery.service.ISaleDailySummaryService;

@Service
public class SaleDailySummaryServiceImpl implements ISaleDailySummaryService
{
    @Autowired
    private SaleDailySummaryMapper saleDailySummaryMapper;
    @Autowired
    private DeliveryRecordMapper deliveryRecordMapper;

    @Override
    public SaleDailySummaryDetailVo selectDetailById(Long id)
    {
        SaleDailySummaryVo summary = saleDailySummaryMapper.selectSummaryById(id);
        if (summary == null)
        {
            return null;
        }
        List<DeliveryRecord> records = deliveryRecordMapper.selectDeliveryRecordListBySummaryId(id);
        SaleDailySummaryDetailVo vo = new SaleDailySummaryDetailVo();
        vo.setSummary(summary);
        vo.setRecords(records.stream().map(this::toVo).collect(Collectors.toList()));
        return vo;
    }

    private DeliveryRecordVo toVo(DeliveryRecord record)
    {
        DeliveryRecordVo vo = new DeliveryRecordVo();
        vo.setId(record.getId());
        vo.setSequenceNo(record.getSequenceNo());
        vo.setDeliveryPersonId(record.getDeliveryPersonId());
        vo.setMerchantId(record.getMerchantId());
        vo.setMerchantName(record.getMerchantName());
        vo.setPaymentMethod(record.getPaymentMethod());
        vo.setReceivableAmount(record.getReceivableAmount());
        vo.setActualReceivedAmount(record.getActualReceivedAmount());
        vo.setActualWeight(record.getActualWeight());
        vo.setNote(record.getNote());
        vo.setDeliveryDate(record.getDeliveryDate());
        vo.setSettleStatus(record.getSettleStatus());
        vo.setSettleSummaryId(record.getSettleSummaryId());
        vo.setCreatedAt(record.getCreatedAt());
        vo.setUpdatedAt(record.getUpdatedAt());
        return vo;
    }
}
