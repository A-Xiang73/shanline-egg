package com.ruoyi.delivery.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.delivery.domain.DeliveryRecord;
import com.ruoyi.delivery.domain.DeliveryRecordItem;
import com.ruoyi.delivery.domain.SaleDailySummary;
import com.ruoyi.delivery.domain.dto.DeliveryRecordCreateDto;
import com.ruoyi.delivery.domain.dto.DeliveryRecordUpdateDto;
import com.ruoyi.delivery.domain.vo.DeliveryRecordVo;
import com.ruoyi.delivery.domain.vo.DeliverySettleVo;
import com.ruoyi.delivery.mapper.DeliveryRecordMapper;
import com.ruoyi.delivery.mapper.SaleDailySummaryMapper;
import com.ruoyi.delivery.service.IDeliveryRecordService;
import com.ruoyi.framework.web.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
public class DeliveryRecordServiceImpl implements IDeliveryRecordService
{
    @Autowired
    private DeliveryRecordMapper deliveryRecordMapper;
    @Autowired
    private SaleDailySummaryMapper saleDailySummaryMapper;
    @Autowired
    private TokenService tokenService;

    @Override
    public DeliveryRecordVo create(DeliveryRecordCreateDto dto, Long userId, String regionCode)
    {
        DeliveryRecord record = new DeliveryRecord();
        record.setSequenceNo("DL" + DateUtils.datePath() + DateUtils.getTime());
        record.setDeliveryPersonId(userId);
        record.setRegionCode(regionCode);
        record.setMerchantId(dto.getMerchantId());
        record.setMerchantName(dto.getMerchantName());
        record.setPaymentMethod(dto.getPaymentMethod());
        record.setReceivableAmount(dto.getReceivableAmount());
        record.setActualReceivedAmount(dto.getActualReceivedAmount());
        record.setActualWeight(dto.getActualWeight());
        record.setNote(dto.getNote());
        record.setDetailJson(JSON.toJSONString(dto.getDetailList()));
        record.setDeliveryDate(dto.getDeliveryDate());
        record.setSettleStatus(0);
        record.setSettleSummaryId(null);
        record.setIsDeleted(0);
        record.setCreatedAt(LocalDateTime.now());
        record.setUpdatedAt(LocalDateTime.now());
        deliveryRecordMapper.insertDeliveryRecord(record);
        return toVo(record);
    }

    @Override
    @Transactional
    public DeliverySettleVo settleCurrentUser(Long userId, String userName, String regionCode, BigDecimal outWeightInput, BigDecimal inWeightInput)
    {
        List<DeliveryRecord> list = deliveryRecordMapper.selectDeliveryRecordList(new DeliveryRecord()).stream()
                .filter(r -> userId == null || userId.equals(r.getDeliveryPersonId()))
                .filter(r -> r.getSettleStatus() == null || r.getSettleStatus() == 0)
                .filter(r -> r.getIsDeleted() == null || r.getIsDeleted() == 0)
                .collect(Collectors.toList());
        if (list.isEmpty()) {
            throw new IllegalArgumentException("没有可结算的配送流水");
        }

        LocalDateTime start = list.stream().map(DeliveryRecord::getCreatedAt).filter(Objects::nonNull).min(LocalDateTime::compareTo).orElse(LocalDateTime.now());
        LocalDateTime end = list.stream().map(DeliveryRecord::getCreatedAt).filter(Objects::nonNull).max(LocalDateTime::compareTo).orElse(LocalDateTime.now());
        BigDecimal wechat = sumByPayment(list, "wechat");
        BigDecimal cash = sumByPayment(list, "cash");
        BigDecimal ticket = sumByPayment(list, "ticket");
        int ticketCount = (int) list.stream().filter(r -> "ticket".equals(r.getPaymentMethod())).count();
        BigDecimal receivable = sum(list.stream().map(DeliveryRecord::getReceivableAmount).collect(Collectors.toList()));
        BigDecimal actual = sum(list.stream().map(DeliveryRecord::getActualReceivedAmount).collect(Collectors.toList()));
        BigDecimal sold = sum(list.stream().map(DeliveryRecord::getActualWeight).collect(Collectors.toList()));
        if (outWeightInput == null || inWeightInput == null) {
            throw new IllegalArgumentException("请先填写出库和入库数据后再结算");
        }
        BigDecimal outWeight = outWeightInput;
        BigDecimal inWeight = inWeightInput;
        BigDecimal error = outWeight.subtract(inWeight).subtract(sold);

        SaleDailySummary summary = new SaleDailySummary();
        long summaryId = System.currentTimeMillis();
        summary.setId(summaryId);
        summary.setDay(start.withHour(0).withMinute(0).withSecond(0).withNano(0));
        summary.setBeginTime(start);
        summary.setEndTime(end);
        summary.setUserName(userName);
        summary.setUserId(userId);
        summary.setRegionCode(regionCode);
        summary.setWechatAmount(wechat);
        summary.setCashAmount(cash);
        summary.setTicketAmount(ticket);
        summary.setTicketCount(ticketCount);
        summary.setOutWeight(outWeight);
        summary.setInWeight(inWeight);
        summary.setSoldWeight(sold);
        summary.setWeightError(error);
        int deliveryDays = DateUtils.differentDaysByMillisecond(DateUtils.toDate(start), DateUtils.toDate(end)) + 1;
        summary.setRemark(buildRemark(list) + "；时间范围：" + start + " ~ " + end + "；配送天数：" + deliveryDays + "天");
        summary.setCreateTime(LocalDateTime.now());
        summary.setUpdateTime(LocalDateTime.now());
        summary.setDeleted(0);
        saleDailySummaryMapper.insertSaleDailySummary(summary);

        for (DeliveryRecord record : list) {
            record.setSettleStatus(1);
            record.setSettleSummaryId(summaryId);
            record.setUpdatedAt(LocalDateTime.now());
            deliveryRecordMapper.updateDeliveryRecord(record);
        }

        DeliverySettleVo vo = new DeliverySettleVo();
        vo.setSummaryId(summaryId);
        vo.setSummaryNo("SUM" + DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now()));
        vo.setSettledCount(list.size());
        return vo;
    }

    @Override
    public int update(Long id, DeliveryRecordUpdateDto dto, Long userId)
    {
        DeliveryRecord record = deliveryRecordMapper.selectDeliveryRecordById(id);
        if (record == null || (record.getIsDeleted() != null && record.getIsDeleted() == 1))
        {
            return 0;
        }
        record.setMerchantId(dto.getMerchantId());
        record.setMerchantName(dto.getMerchantName());
        record.setPaymentMethod(dto.getPaymentMethod());
        record.setReceivableAmount(dto.getReceivableAmount());
        record.setActualReceivedAmount(dto.getActualReceivedAmount());
        record.setActualWeight(dto.getActualWeight());
        record.setNote(dto.getNote());
        record.setDetailJson(JSON.toJSONString(dto.getDetailList()));
        record.setDeliveryDate(dto.getDeliveryDate());
        record.setUpdatedAt(LocalDateTime.now());
        return deliveryRecordMapper.updateDeliveryRecord(record);
    }

    @Override
    public DeliveryRecordVo selectById(Long id)
    {
        DeliveryRecord record = deliveryRecordMapper.selectDeliveryRecordById(id);
        if (record == null || (record.getIsDeleted() != null && record.getIsDeleted() == 1))
        {
            return null;
        }
        return toVo(record);
    }

    @Override
    public List<DeliveryRecordVo> selectList(DeliveryRecord filter, Long userId, boolean admin)
    {
        List<DeliveryRecord> list = deliveryRecordMapper.selectDeliveryRecordList(filter);
        return list.stream()
                .filter(r -> admin || (userId != null && userId.equals(r.getDeliveryPersonId())))
                .filter(r -> r.getIsDeleted() == null || r.getIsDeleted() == 0)
                .map(this::toVo)
                .collect(Collectors.toList());
    }

    @Override
    public int softDelete(Long id)
    {
        return deliveryRecordMapper.deleteDeliveryRecordById(id);
    }

    private BigDecimal sumByPayment(List<DeliveryRecord> records, String method)
    {
        return sum(records.stream().filter(r -> method.equals(r.getPaymentMethod())).map(DeliveryRecord::getActualReceivedAmount).collect(Collectors.toList()));
    }

    private BigDecimal sum(List<BigDecimal> values)
    {
        return values.stream().filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private String buildRemark(List<DeliveryRecord> records)
    {
        return records.stream()
                .map(r -> {
                    String merchant = StringUtils.hasText(r.getMerchantName()) ? r.getMerchantName() : "未知商家";
                    String note = StringUtils.hasText(r.getNote()) ? r.getNote() : "";
                    return note.isBlank() ? merchant : merchant + "-" + note;
                })
                .distinct()
                .collect(Collectors.joining("；"));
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
        vo.setRegionCode(record.getRegionCode());
        vo.setReceivableAmount(record.getReceivableAmount());
        vo.setActualReceivedAmount(record.getActualReceivedAmount());
        vo.setActualWeight(record.getActualWeight());
        vo.setNote(record.getNote());
        vo.setDeliveryDate(record.getDeliveryDate());
        vo.setSettleStatus(record.getSettleStatus());
        vo.setSettleSummaryId(record.getSettleSummaryId());
        vo.setCreatedAt(record.getCreatedAt());
        vo.setUpdatedAt(record.getUpdatedAt());
        try {
            vo.setDetailList(JSON.parseArray(record.getDetailJson(), DeliveryRecordItem.class));
        }
        catch (Exception e)
        {
            vo.setDetailList(new ArrayList<>());
        }
        return vo;
    }
}
