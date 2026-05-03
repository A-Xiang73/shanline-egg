package com.ruoyi.delivery.service;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.delivery.domain.DeliveryRecord;
import com.ruoyi.delivery.domain.dto.DeliveryRecordCreateDto;
import com.ruoyi.delivery.domain.dto.DeliveryRecordUpdateDto;
import com.ruoyi.delivery.domain.vo.DeliveryRecordVo;
import com.ruoyi.delivery.domain.vo.DeliverySettleVo;

public interface IDeliveryRecordService
{
    DeliveryRecordVo create(DeliveryRecordCreateDto dto, Long userId, String regionCode);
    int update(Long id, DeliveryRecordUpdateDto dto, Long userId);
    DeliveryRecordVo selectById(Long id);
    List<DeliveryRecordVo> selectList(DeliveryRecord filter, Long userId, boolean admin);
    DeliverySettleVo settleCurrentUser(Long userId, String userName, String regionCode, BigDecimal outWeight, BigDecimal inWeight);
    int softDelete(Long id);
}
