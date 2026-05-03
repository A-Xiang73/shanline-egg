package com.ruoyi.system.mapper;

import java.util.List;
import java.util.Set;

import com.ruoyi.system.domain.SlRegion;
import org.apache.ibatis.annotations.Param;

/**
 * 地区表Mapper接口
 * 
 * @author axiang
 * @date 2026-01-11
 */
public interface SlRegionMapper 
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
     * 删除地区表
     * 
     * @param id 地区表主键
     * @return 结果
     */
    public int deleteSlRegionById(Long id);

    /**
     * 批量删除地区表
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSlRegionByIds(Long[] ids);

    List<SlRegion> selectByCodes(@Param("regionCodes") Set<String> regionCodes);
}
