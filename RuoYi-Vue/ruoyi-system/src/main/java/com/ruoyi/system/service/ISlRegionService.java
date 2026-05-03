package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.SlRegion;

/**
 * 地区表Service接口
 * 
 * @author axiang
 * @date 2026-01-11
 */
public interface ISlRegionService 
{
    /**
     * 查询地区表
     * 
     * @param id 地区表主键
     * @return 地区表
     */
    public SlRegion selectSlRegionById(Long id);

    /**
     * 查询地区表列表
     * 
     * @param slRegion 地区表
     * @return 地区表集合
     */
    public List<SlRegion> selectSlRegionList(SlRegion slRegion);

    /**
     * 新增地区表
     * 
     * @param slRegion 地区表
     * @return 结果
     */
    public int insertSlRegion(SlRegion slRegion);

    /**
     * 修改地区表
     * 
     * @param slRegion 地区表
     * @return 结果
     */
    public int updateSlRegion(SlRegion slRegion);

    /**
     * 批量删除地区表
     * 
     * @param ids 需要删除的地区表主键集合
     * @return 结果
     */
    public int deleteSlRegionByIds(Long[] ids);

    /**
     * 删除地区表信息
     * 
     * @param id 地区表主键
     * @return 结果
     */
    public int deleteSlRegionById(Long id);
}
