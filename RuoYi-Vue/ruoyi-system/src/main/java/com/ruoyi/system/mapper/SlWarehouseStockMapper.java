package com.ruoyi.system.mapper;

import java.util.List;
import java.util.Set;

import com.ruoyi.system.domain.SlWarehouseStock;
import org.apache.ibatis.annotations.Param;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
public interface SlWarehouseStockMapper 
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
     * 删除【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSlWarehouseStockById(Long id);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSlWarehouseStockByIds(Long[] ids);

    int insertBatch(List<SlWarehouseStock> stocks);

    List<SlWarehouseStock> selectByWarehouseId(@Param("houseId") Long id);

    List<SlWarehouseStock> selectByWarehouseIds(@Param("houseIds") Set<Long> houseIds);

    SlWarehouseStock selectByWarehouseIdAndGoodsId(@Param("houseId") Long houseId, @Param("goodsId") Long goodsId);
}
