package com.ruoyi.delivery.mapper;

import java.util.List;
import com.ruoyi.delivery.domain.DeliveryRecord;
import com.ruoyi.delivery.domain.SaleDailySummary;
import com.ruoyi.delivery.domain.dto.SaleDailySummaryQueryDto;
import com.ruoyi.delivery.domain.vo.SaleDailySummaryVo;

public interface SaleDailySummaryMapper
{
    int insertSaleDailySummary(SaleDailySummary summary);
    SaleDailySummaryVo selectSummaryById(Long id);
    List<SaleDailySummaryVo> selectSummaryList(SaleDailySummaryQueryDto query);
    List<DeliveryRecord> selectRecordsBySummaryIds(List<Long> summaryIds);
}
