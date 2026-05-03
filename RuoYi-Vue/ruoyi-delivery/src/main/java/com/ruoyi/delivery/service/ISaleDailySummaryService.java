package com.ruoyi.delivery.service;

import com.ruoyi.delivery.domain.vo.SaleDailySummaryDetailVo;

public interface ISaleDailySummaryService
{
    SaleDailySummaryDetailVo selectDetailById(Long id);
}
