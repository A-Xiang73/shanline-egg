package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.SlWarehouseLog;

/**
 * 仓库日志Mapper接口
 *
 * @author ruoyi
 * @date 2026-01-18
 */
public interface SlWarehouseLogMapper
{
    /**
     * 查询仓库日志
     *
     * @param id 仓库日志主键
     * @return 仓库日志
     */
    public SlWarehouseLog selectSlWarehouseLogById(Long id);

    /**
     * 查询仓库日志列表
     *
     * @param slWarehouseLog 仓库日志
     * @return 仓库日志集合
     */
    public List<SlWarehouseLog> selectSlWarehouseLogList(SlWarehouseLog slWarehouseLog);

    /**
     * 新增仓库日志
     *
     * @param slWarehouseLog 仓库日志
     * @return 结果
     */
    public int insertSlWarehouseLog(SlWarehouseLog slWarehouseLog);

    /**
     * 修改仓库日志
     *
     * @param slWarehouseLog 仓库日志
     * @return 结果
     */
    public int updateSlWarehouseLog(SlWarehouseLog slWarehouseLog);

    /**
     * 删除仓库日志
     *
     * @param id 仓库日志主键
     * @return 结果
     */
    public int deleteSlWarehouseLogById(Long id);

    /**
     * 批量删除仓库日志
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSlWarehouseLogByIds(Long[] ids);
}
