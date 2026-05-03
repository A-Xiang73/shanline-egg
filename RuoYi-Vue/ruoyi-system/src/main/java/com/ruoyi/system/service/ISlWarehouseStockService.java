package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.SlWarehouseStock;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
public interface ISlWarehouseStockService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SlWarehouseStock selectSlWarehouseStockById(Long id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param slWarehouseStock 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SlWarehouseStock> selectSlWarehouseStockList(SlWarehouseStock slWarehouseStock);

    /**
     * 新增【请填写功能名称】
     * 
     * @param slWarehouseStock 【请填写功能名称】
     * @return 结果
     */
    public int insertSlWarehouseStock(SlWarehouseStock slWarehouseStock);

    /**
     * 修改【请填写功能名称】
     * 
     * @param slWarehouseStock 【请填写功能名称】
     * @return 结果
     */
    public int updateSlWarehouseStock(SlWarehouseStock slWarehouseStock);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteSlWarehouseStockByIds(Long[] ids);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSlWarehouseStockById(Long id);
}
