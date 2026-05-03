package com.ruoyi.system.mapper;

import java.util.List;
import java.util.Set;

import com.ruoyi.system.domain.SlWarehouseAccount;
import org.apache.ibatis.annotations.Param;
import org.springframework.security.core.parameters.P;

/**
 * 仓库账户Mapper接口
 *
 * @author ruoyi
 * @date 2026-01-18
 */
public interface SlWarehouseAccountMapper
{
    /**
     * 查询仓库账户
     *
     * @param id 仓库账户主键
     * @return 仓库账户
     */
    public SlWarehouseAccount selectSlWarehouseAccountById(Long id);

    /**
     * 查询仓库账户列表
     *
     * @param slWarehouseAccount 仓库账户
     * @return 仓库账户集合
     */
    public List<SlWarehouseAccount> selectSlWarehouseAccountList(SlWarehouseAccount slWarehouseAccount);

    /**
     * 新增仓库账户
     *
     * @param slWarehouseAccount 仓库账户
     * @return 结果
     */
    public int insertSlWarehouseAccount(SlWarehouseAccount slWarehouseAccount);

    /**
     * 修改仓库账户
     *
     * @param slWarehouseAccount 仓库账户
     * @return 结果
     */
    public int updateSlWarehouseAccount(SlWarehouseAccount slWarehouseAccount);

    /**
     * 删除仓库账户
     *
     * @param id 仓库账户主键
     * @return 结果
     */
    public int deleteSlWarehouseAccountById(Long id);

    /**
     * 批量删除仓库账户
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSlWarehouseAccountByIds(Long[] ids);

    List<SlWarehouseAccount> selectByHouseIds(@Param("houseIds") Set<Long> houseIds);
}
