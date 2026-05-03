package com.ruoyi.system.service;

import java.util.List;

import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.system.domain.SlWarehouse;
import com.ruoyi.system.domain.query.req.StockUpdateReq;
import com.ruoyi.system.domain.query.req.WarehouseAddReq;
import com.ruoyi.system.domain.query.req.WarehouseQueryReq;
import com.ruoyi.system.domain.query.req.WarehouseUpdateReq;
import com.ruoyi.system.domain.vo.SlWarehouseVo;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
public interface ISlWarehouseService 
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
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteSlWarehouseByIds(Long[] ids);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSlWarehouseById(Long id);

    /**
     * 根据ids查询仓库信息
     * @param houseIds
     * @return
     */
    List<SlWarehouse> selectByIds(List<Long> houseIds);

    TableDataInfo pageList(WarehouseQueryReq req);

    void addWarehouse(WarehouseAddReq req);

    SlWarehouseVo detail(Long id);


    void accountEdit(WarehouseUpdateReq updateReq);

    void stockEdit(StockUpdateReq updateReq);
}
