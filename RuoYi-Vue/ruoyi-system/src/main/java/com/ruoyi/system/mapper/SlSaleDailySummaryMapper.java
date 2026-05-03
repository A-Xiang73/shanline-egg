package com.ruoyi.system.mapper;

import java.util.List;

import com.ruoyi.common.query.PageQuery;
import com.ruoyi.system.domain.SlSaleDailySummary;
import com.ruoyi.system.domain.page.SummaryPageQuery;
import com.ruoyi.system.domain.query.SummaryQueryParam;
import com.ruoyi.system.domain.vo.SlSummaryStatisticsVo;
import org.apache.ibatis.annotations.Param;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
public interface SlSaleDailySummaryMapper 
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
     * 删除【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSlSaleDailySummaryById(Long id);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSlSaleDailySummaryByIds(Long[] ids);

    SlSummaryStatisticsVo statisticsAmount(@Param("params") SummaryQueryParam param);

    List<SlSaleDailySummary> listParams(@Param("params") SummaryQueryParam summaryQueryParam, @Param("page") PageQuery page);

    Long countParams(@Param("params") SummaryQueryParam summaryQueryParam);
}
