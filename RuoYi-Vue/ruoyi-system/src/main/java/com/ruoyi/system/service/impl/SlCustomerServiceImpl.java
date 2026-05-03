package com.ruoyi.system.service.impl;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import cn.hutool.core.util.IdUtil;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BillStatus;
import com.ruoyi.common.enums.CustomerStatus;
import com.ruoyi.common.query.PageQuery;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.stream.StreamUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.system.domain.SlReceiptBill;
import com.ruoyi.system.domain.SlRegion;
import com.ruoyi.system.domain.query.BillQueryParam;
import com.ruoyi.system.domain.query.CustomerQueryParam;
import com.ruoyi.system.domain.query.UserQueryParam;
import com.ruoyi.system.domain.query.req.BasePageQuery;
import com.ruoyi.system.domain.vo.StatisticsCustomerDataVo;
import com.ruoyi.system.domain.vo.StatisticsCustomerVo;
import com.ruoyi.system.mapper.SlReceiptBillMapper;
import com.ruoyi.system.mapper.SlRegionMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SlCustomerMapper;
import com.ruoyi.system.domain.SlCustomer;
import com.ruoyi.system.service.ISlCustomerService;

import javax.validation.constraints.Size;

/**
 * 顾客Service业务层处理
 * 
 * @author axiang
 * @date 2026-01-11
 */
@Service
public class SlCustomerServiceImpl implements ISlCustomerService 
{
    @Autowired
    private SlCustomerMapper slCustomerMapper;
    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private SlRegionMapper slRegionMapper;
    @Autowired
    private SlReceiptBillMapper slReceiptBillMapper;

    /**
     * 查询顾客
     * 
     * @param id 顾客主键
     * @return 顾客
     */
    @Override
    public SlCustomer selectSlCustomerById(Long id)
    {
        return slCustomerMapper.selectSlCustomerById(id);
    }

    /**
     * 查询顾客列表
     * 
     * @param slCustomer 顾客
     * @return 顾客
     */
    @Override
    public List<SlCustomer> selectSlCustomerList(SlCustomer slCustomer) {
        List<SlCustomer> slCustomers = slCustomerMapper.selectSlCustomerList(slCustomer);
        if(CollectionUtils.isEmpty(slCustomers)){
            return new ArrayList<>();
        }
        Set<Long> userIds = StreamUtils.toSet(slCustomers, SlCustomer::getResponsibleUserId);
        Set<String> regionCodes = StreamUtils.toSet(slCustomers, SlCustomer::getRegionCode);
        UserQueryParam userQueryParam = new UserQueryParam();
        userQueryParam.setUserIds(userIds);
        List<SysUser> sysUsers = sysUserMapper.listParams(userQueryParam, null);
        HashMap<Long,String> nameMap = StreamUtils.toMap2(sysUsers, SysUser::getUserId, SysUser::getNickName);
        List<SlRegion> slRegions = slRegionMapper.selectByCodes(regionCodes);
        HashMap<String,String> regionMap = StreamUtils.toMap2(slRegions, SlRegion::getCode, SlRegion::getName);
        for (SlCustomer customer : slCustomers) {
            customer.setResponsibleUserName(nameMap.get(customer.getResponsibleUserId()));
            customer.setRegionName(regionMap.get(customer.getRegionCode()));
            customer.setStatusName(CustomerStatus.getDescByCode(customer.getStatus()));
        }
        return slCustomers;
    }


    /**
     * 新增顾客
     * 
     * @param slCustomer 顾客
     * @return 结果
     */
    @Override
    public int insertSlCustomer(SlCustomer slCustomer)
    {
        slCustomer.setId(IdUtil.getSnowflake().nextId());
        slCustomer.setUpdateTime(DateUtils.getNowDate());
        slCustomer.setCreateTime(DateUtils.getNowDate());
        return slCustomerMapper.insertSlCustomer(slCustomer);
    }

    /**
     * 修改顾客
     * 
     * @param slCustomer 顾客
     * @return 结果
     */
    @Override
    public int updateSlCustomer(SlCustomer slCustomer)
    {
        slCustomer.setUpdateTime(DateUtils.getNowDate());
        return slCustomerMapper.updateSlCustomer(slCustomer);
    }

    /**
     * 批量删除顾客
     * 
     * @param ids 需要删除的顾客主键
     * @return 结果
     */
    @Override
    public int deleteSlCustomerByIds(Long[] ids)
    {
        return slCustomerMapper.deleteSlCustomerByIds(ids);
    }

    /**
     * 删除顾客信息
     * 
     * @param id 顾客主键
     * @return 结果
     */
    @Override
    public int deleteSlCustomerById(Long id)
    {
        return slCustomerMapper.deleteSlCustomerById(id);
    }

    @Override
    public List<SlCustomer> listParams(CustomerQueryParam customerQueryParam, PageQuery page) {
        return slCustomerMapper.listParams(customerQueryParam,page);
    }

    @Override
    public TableDataInfo<StatisticsCustomerVo> statisticsList(BasePageQuery query) {
        //todo 数据量小不用统计表 直接查的全部用户 没分页
        CustomerQueryParam params = buildCustomerParams(query);
        Long count  = slCustomerMapper.countParams(params);
        if (count <=0){
            return TableDataInfo.build(new ArrayList<>(),0);
        }
        List<SlCustomer> slCustomers = slCustomerMapper.listParams(params, null);
        List<StatisticsCustomerVo> statisticsCustomerVos =translateStatisticsVo(slCustomers);
        //排序字段为空默认总消费金额排序
        if (StringUtils.isEmpty(query.getOrderColumn())){
            query.setOrderColumn("totalMoney");
        }
        sortParams(statisticsCustomerVos, query.getOrderColumn(), query.getIsAsc());
        int fromIndex = query.getOffset();
        int toIndex = Math.min(fromIndex + query.getPageSize(), statisticsCustomerVos.size());
        List<StatisticsCustomerVo> pageData = statisticsCustomerVos.subList(fromIndex, toIndex);
        return TableDataInfo.build(pageData,count);
    }

    private void sortParams(List<StatisticsCustomerVo> list, String orderColumn, String isAsc) {
        if (CollectionUtils.isEmpty(list) || orderColumn == null || isAsc == null) {
            return;
        }

        boolean ascending = "asc".equalsIgnoreCase(isAsc);

        try {
            // 递归查找字段（包括父类）
            Field field = findField(StatisticsCustomerVo.class, orderColumn);
            field.setAccessible(true); // 允许访问私有字段

            // 构建比较器
            Comparator<StatisticsCustomerVo> comparator = (o1, o2) -> {
                try {
                    Object value1 = field.get(o1);
                    Object value2 = field.get(o2);

                    if (value1 instanceof Comparable && value2 instanceof Comparable) {
                        @SuppressWarnings("unchecked")
                        int result = ((Comparable<Object>) value1).compareTo(value2);
                        return ascending ? result : -result;
                    } else {
                        throw new IllegalArgumentException("字段类型不支持比较: " + orderColumn);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("无法访问字段: " + orderColumn, e);
                }
            };

            // 执行排序
            list.sort(comparator);
        } catch (NoSuchFieldException e) {
            throw new IllegalArgumentException("字段不存在: " + orderColumn, e);
        }
    }

    // 递归查找字段（包括父类）
    private Field findField(Class<?> clazz, String fieldName) throws NoSuchFieldException {
        try {
            return clazz.getDeclaredField(fieldName);
        } catch (NoSuchFieldException e) {
            Class<?> superClass = clazz.getSuperclass();
            if (superClass != null) {
                return findField(superClass, fieldName);
            }
            throw e;
        }
    }



    @Override
    public StatisticsCustomerDataVo statisticsTotal(PageQuery query) {
        CustomerQueryParam params = buildCustomerParams(query);
        Long count  = slCustomerMapper.countParams(params);
        if (count <=0){
            return new StatisticsCustomerVo();
        }
        List<SlCustomer> slCustomers = slCustomerMapper.listParams(params, query);
        List<StatisticsCustomerVo> statisticsCustomerVos =translateStatisticsVo(slCustomers);
        Integer notSettledCount = 0;
        BigDecimal notSettledMoney = BigDecimal.ZERO;
        Integer settledCount = 0;
        BigDecimal settledMoney = BigDecimal.ZERO;
        StatisticsCustomerDataVo data = new StatisticsCustomerDataVo();
        for (StatisticsCustomerVo vo : statisticsCustomerVos) {
            notSettledCount += vo.getUnsettledTicket();
            notSettledMoney = notSettledMoney.add(vo.getUnsettledMoney());
            settledCount += vo.getSettledTicket();
            settledMoney = settledMoney.add(vo.getSettledMoney());
        }
        data.setTotalTicket(notSettledCount+settledCount);
        data.setTotalMoney(notSettledMoney.add(settledMoney));
        data.setUnsettledTicket(notSettledCount);
        data.setUnsettledMoney(notSettledMoney);
        data.setSettledTicket(settledCount);
        data.setSettledMoney(settledMoney);
        return data;


    }

    private List<StatisticsCustomerVo> translateStatisticsVo(List<SlCustomer> slCustomers) {
        if(CollectionUtils.isEmpty(slCustomers)){
            return new ArrayList<>();
        }
        Set<String> regionCodes = StreamUtils.toSet(slCustomers, SlCustomer::getRegionCode);
        Map<String, String> regionMap = StreamUtils.toMap2(slRegionMapper.selectByCodes(regionCodes), SlRegion::getCode, SlRegion::getName);

        Set<Long> customerIds = StreamUtils.toSet(slCustomers, SlCustomer::getId);
        BillQueryParam param = new BillQueryParam();
        param.setCustomerIds(customerIds);
        List<SlReceiptBill> slReceiptBills = slReceiptBillMapper.listParams(param, null);
        Map<Long, List<SlReceiptBill>> billGroupByCId = StreamUtils.groupToMap(slReceiptBills, SlReceiptBill::getCustomerId);

        return slCustomers.stream().map(slCustomer -> {
            List<SlReceiptBill> bills = billGroupByCId.get(slCustomer.getId());
            List<SlReceiptBill> settledBills = StreamUtils.filter(bills, bill -> bill.getStatus().equals(BillStatus.SETTLED.getCode()));
            if (CollectionUtils.isNotEmpty(bills)){
                bills.removeAll(settledBills);
            }
            Integer notSettledCount = 0;
            BigDecimal notSettledMoney = BigDecimal.ZERO;
            Integer settledCount = 0;
            BigDecimal settledMoney = BigDecimal.ZERO;
            if (CollectionUtils.isNotEmpty(bills)){
                notSettledCount = bills.stream().map(SlReceiptBill::getTicketCount).reduce(0, Integer::sum);
                notSettledMoney = bills.stream().map(SlReceiptBill::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
            }
            if (CollectionUtils.isNotEmpty(settledBills)){
                settledCount = settledBills.stream().map(SlReceiptBill::getTicketCount).reduce(0, Integer::sum);
                settledMoney = settledBills.stream().map(SlReceiptBill::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
            }

            StatisticsCustomerVo statisticsCustomerVo = new StatisticsCustomerVo();
            BeanUtils.copyProperties(slCustomer,statisticsCustomerVo);
            statisticsCustomerVo.setCustomerId(slCustomer.getId().toString());
            statisticsCustomerVo.setCustomerName(slCustomer.getName());
            statisticsCustomerVo.setStatusName(CustomerStatus.getDescByCode(slCustomer.getStatus()));
            statisticsCustomerVo.setRegionName(regionMap.get(slCustomer.getRegionCode()));
            statisticsCustomerVo.setTotalTicket(notSettledCount + settledCount);
            statisticsCustomerVo.setTotalMoney(notSettledMoney.add(settledMoney));
            statisticsCustomerVo.setUnsettledTicket(notSettledCount);
            statisticsCustomerVo.setUnsettledMoney(notSettledMoney);
            statisticsCustomerVo.setSettledTicket(settledCount);
            statisticsCustomerVo.setSettledMoney(settledMoney);
            return statisticsCustomerVo;
        }).collect(Collectors.toList());
    }

    private CustomerQueryParam buildCustomerParams(PageQuery query) {
        CustomerQueryParam params = new CustomerQueryParam();
        BeanUtils.copyProperties(query,params);
        return params;
    }
}
