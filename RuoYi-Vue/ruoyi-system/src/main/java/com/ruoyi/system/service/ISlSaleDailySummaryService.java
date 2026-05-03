package com.ruoyi.system.service;

import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.system.domain.SlSaleDailySummary;
import com.ruoyi.system.domain.page.SummaryPageQuery;
import com.ruoyi.system.domain.vo.SlSummaryStatisticsVo;

import java.util.List;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
public interface ISlSaleDailySummaryService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SlSaleDailySummary selectSlSaleDailySummaryById(Long id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param slSaleDailySummary 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SlSaleDailySummary> selectSlSaleDailySummaryList(SlSaleDailySummary slSaleDailySummary);

    /**
     * 新增【请填写功能名称】
     * 
     * @param slSaleDailySummary 【请填写功能名称】
     * @return 结果
     */
    public int insertSlSaleDailySummary(SlSaleDailySummary slSaleDailySummary);

    /**
     * 修改【请填写功能名称】
     * 
     * @param slSaleDailySummary 【请填写功能名称】
     * @return 结果
     */
    public int updateSlSaleDailySummary(SlSaleDailySummary slSaleDailySummary);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteSlSaleDailySummaryByIds(Long[] ids);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSlSaleDailySummaryById(Long id);

    SlSummaryStatisticsVo statisticsAmount(SummaryPageQuery query);

    TableDataInfo<SlSaleDailySummary> pageList(SummaryPageQuery query);
}
