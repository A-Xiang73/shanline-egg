package com.ruoyi.system.mapper;

import java.util.List;
import java.util.Set;

import com.ruoyi.common.query.PageQuery;
import com.ruoyi.system.domain.SlCustomer;
import com.ruoyi.system.domain.query.CustomerQueryParam;
import org.apache.ibatis.annotations.Param;

/**
 * 顾客Mapper接口
 * 
 * @author axiang
 * @date 2026-01-11
 */
public interface SlCustomerMapper 
{
    /**
     * 查询顾客
     * 
     * @param id 顾客主键
     * @return 顾客
     */
    public SlCustomer selectSlCustomerById(Long id);

    /**
     * 查询顾客列表
     * 
     * @param slCustomer 顾客
     * @return 顾客集合
     */
    public List<SlCustomer> selectSlCustomerList(SlCustomer slCustomer);

    /**
     * 新增顾客
     * 
     * @param slCustomer 顾客
     * @return 结果
     */
    public int insertSlCustomer(SlCustomer slCustomer);

    /**
     * 修改顾客
     * 
     * @param slCustomer 顾客
     * @return 结果
     */
    public int updateSlCustomer(SlCustomer slCustomer);

    /**
     * 删除顾客
     * 
     * @param id 顾客主键
     * @return 结果
     */
    public int deleteSlCustomerById(Long id);

    /**
     * 批量删除顾客
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSlCustomerByIds(Long[] ids);

    List<SlCustomer> listParams(@Param("params") CustomerQueryParam customerQueryParam,@Param("page") PageQuery page);

    List<SlCustomer> selectByIds(@Param("ids") Set<Long> customerIds);

    List<SlCustomer> likeByName(@Param("name") String customerName);

    Long countParams(@Param("params") CustomerQueryParam params);
}
