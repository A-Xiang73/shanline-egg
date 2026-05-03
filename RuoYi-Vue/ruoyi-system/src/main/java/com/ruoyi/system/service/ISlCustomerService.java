package com.ruoyi.system.service;

import java.util.List;

import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.query.PageQuery;
import com.ruoyi.system.domain.SlCustomer;
import com.ruoyi.system.domain.query.CustomerQueryParam;
import com.ruoyi.system.domain.query.req.BasePageQuery;
import com.ruoyi.system.domain.vo.StatisticsCustomerDataVo;
import com.ruoyi.system.domain.vo.StatisticsCustomerVo;

/**
 * 顾客Service接口
 * 
 * @author axiang
 * @date 2026-01-11
 */
public interface ISlCustomerService 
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
     * 批量删除顾客
     * 
     * @param ids 需要删除的顾客主键集合
     * @return 结果
     */
    public int deleteSlCustomerByIds(Long[] ids);

    /**
     * 删除顾客信息
     * 
     * @param id 顾客主键
     * @return 结果
     */
    public int deleteSlCustomerById(Long id);

    List<SlCustomer> listParams(CustomerQueryParam customerQueryParam, PageQuery page);

    TableDataInfo<StatisticsCustomerVo> statisticsList(BasePageQuery query);

    StatisticsCustomerDataVo statisticsTotal(PageQuery query);
}
