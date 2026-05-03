package com.ruoyi.system.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.system.domain.SlWarehouse;
import org.apache.ibatis.annotations.Param;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
public interface SlWarehouseMapper
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SlWarehouse selectSlWarehouseById(Long id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param slWarehouse 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SlWarehouse> selectSlWarehouseList(SlWarehouse slWarehouse);

    /**
     * 新增【请填写功能名称】
     * 
     * @param slWarehouse 【请填写功能名称】
     * @return 结果
     */
    public int insertSlWarehouse(SlWarehouse slWarehouse);

    /**
     * 修改【请填写功能名称】
     * 
     * @param slWarehouse 【请填写功能名称】
     * @return 结果
     */
    public int updateSlWarehouse(SlWarehouse slWarehouse);

    /**
     * 删除【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSlWarehouseById(Long id);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSlWarehouseByIds(Long[] ids);

    List<SlWarehouse> selectBatchIds(@Param("ids") List<Long> ids);
}
