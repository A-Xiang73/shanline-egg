package com.ruoyi.system.service.impl;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import cn.hutool.core.util.IdUtil;
import com.github.pagehelper.PageInfo;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.PageUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.stream.StreamUtils;
import com.ruoyi.system.domain.*;
import com.ruoyi.system.domain.query.WarehouseQueryParam;
import com.ruoyi.system.domain.query.req.*;
import com.ruoyi.system.domain.vo.SlWarehouseVo;
import com.ruoyi.system.mapper.*;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.service.ISlWarehouseService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2026-01-01
 */
@Service
public class SlWarehouseServiceImpl implements ISlWarehouseService {
    @Autowired
    private SlWarehouseMapper slWarehouseMapper;
    @Autowired
    private SlWarehouseStockMapper slWarehouseStockMapper;
    @Autowired
    private SlWarehouseAccountMapper slWarehouseAccountMapper;
    @Autowired
    private SlWarehouseLogMapper slWarehouseLogMapper;
    @Autowired
    private SlGoodsMapper slGoodsMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public SlWarehouse selectSlWarehouseById(Long id) {
        return slWarehouseMapper.selectSlWarehouseById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param slWarehouse 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<SlWarehouse> selectSlWarehouseList(SlWarehouse slWarehouse) {
        return slWarehouseMapper.selectSlWarehouseList(slWarehouse);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param slWarehouse 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertSlWarehouse(SlWarehouse slWarehouse) {
        return slWarehouseMapper.insertSlWarehouse(slWarehouse);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param slWarehouse 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateSlWarehouse(SlWarehouse slWarehouse) {
        return slWarehouseMapper.updateSlWarehouse(slWarehouse);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSlWarehouseByIds(Long[] ids) {
        return slWarehouseMapper.deleteSlWarehouseByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSlWarehouseById(Long id) {
        return slWarehouseMapper.deleteSlWarehouseById(id);
    }

    @Override
    public List<SlWarehouse> selectByIds(List<Long> houseIds) {
        return slWarehouseMapper.selectBatchIds(houseIds);
    }

    @Override
    public TableDataInfo pageList(WarehouseQueryReq req) {
        SlWarehouse slWarehouse = new SlWarehouse();
        BeanUtils.copyProperties(req, slWarehouse);
        PageUtils.startPage();
        List<SlWarehouse> slWarehouses = slWarehouseMapper.selectSlWarehouseList(slWarehouse);
        List<SlWarehouseVo> slWarehouseVos = buildWarehouseVo(slWarehouses);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(HttpStatus.SUCCESS);
        rspData.setMsg("查询成功");
        rspData.setRows(slWarehouseVos);
        rspData.setTotal(new PageInfo(slWarehouses).getTotal());
        return rspData;
    }

    private List<SlWarehouseVo> buildWarehouseVo(List<SlWarehouse> slWarehouses) {
        if (CollectionUtils.isEmpty(slWarehouses)){
            return new ArrayList<>();
        }
        Set<Long> houseIds = StreamUtils.toSet(slWarehouses, SlWarehouse::getId);

        List<SlWarehouseAccount> slWarehouseAccounts =slWarehouseAccountMapper.selectByHouseIds(houseIds);
        Map<Long, SlWarehouseAccount> houseAccountMap = StreamUtils.toMap(slWarehouseAccounts, SlWarehouseAccount::getId);
        List<SlWarehouseStock> slWarehouseStocks = slWarehouseStockMapper.selectByWarehouseIds(Sets.newHashSet(houseIds));
        Map<Long, List<SlWarehouseStock>> stocksMap = StreamUtils.groupToMap(slWarehouseStocks, SlWarehouseStock::getHouseId);
        return slWarehouses.stream().map(slWarehouse -> {
            Long houseId = slWarehouse.getId();
            SlWarehouseVo slWarehouseVo = new SlWarehouseVo();
            slWarehouseVo.setId(houseId);
            BeanUtils.copyProperties(slWarehouse, slWarehouseVo);
            SlWarehouseAccount slWarehouseAccount = houseAccountMap.get(houseId);
            if (slWarehouseAccount != null) {
                BeanUtils.copyProperties(slWarehouseAccount, slWarehouseVo);
                slWarehouseVo.setAvailableAmount(slWarehouseAccount.getWechatAmount().add(slWarehouseAccount.getCashAmount()));
            }
            List<SlWarehouseStock> stocks = stocksMap.get(houseId);
            slWarehouseVo.setStocks(stocks);
            slWarehouseVo.setTotalStock(StreamUtils.toList(stocks, SlWarehouseStock::getStock).stream().reduce(BigDecimal::add).orElse(BigDecimal.ZERO));
            return slWarehouseVo;
        }).collect(Collectors.toList());
    }

    private WarehouseQueryParam buildWarehouseQueryParams(WarehouseQueryReq req) {
        WarehouseQueryParam params = new WarehouseQueryParam();
        BeanUtils.copyProperties(req, params);
        return params;
    }

    @Override
    @Transactional(rollbackFor = {Exception.class, RuntimeException.class})
    public void addWarehouse(WarehouseAddReq req) {
        Long houseId = IdUtil.getSnowflake().nextId();
        List<SlWarehouseStock> stocks = buildStock(req.getStocks(), houseId);
        SlWarehouse slWarehouse = new SlWarehouse();
        BeanUtils.copyProperties(req, slWarehouse);
        slWarehouse.setId(houseId);
        //事务插入
        SlWarehouseAccount slWarehouseAccount = new SlWarehouseAccount();
        BeanUtils.copyProperties(req, slWarehouseAccount);
        slWarehouseAccount.setId(houseId);
        slWarehouseAccountMapper.insertSlWarehouseAccount(slWarehouseAccount);
        slWarehouseMapper.insertSlWarehouse(slWarehouse);
        slWarehouseStockMapper.insertBatch(stocks);
        //todo 异步新增仓库记录日志
    }

    @Override
    public SlWarehouseVo detail(Long id) {
        SlWarehouse slWarehouse = slWarehouseMapper.selectSlWarehouseById(id);
        SlWarehouseAccount slWarehouseAccount = slWarehouseAccountMapper.selectSlWarehouseAccountById(id);
        SlWarehouseVo slWarehouseVo = new SlWarehouseVo();
        BeanUtils.copyProperties(slWarehouseAccount, slWarehouseVo);
        BeanUtils.copyProperties(slWarehouse, slWarehouseVo);
        List<SlWarehouseStock> stocks = slWarehouseStockMapper.selectByWarehouseId(id);
        if (CollectionUtils.isNotEmpty(stocks)) {
            BigDecimal totalStock = StreamUtils.toList(stocks, SlWarehouseStock::getStock).stream().reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
            List<Long> goodsIds = StreamUtils.toList(stocks, SlWarehouseStock::getGoodsId);
            List<SlGoods> slGoods = slGoodsMapper.selectBatchIds(goodsIds);
            Map<Long, SlGoods> map = StreamUtils.toMap(slGoods, SlGoods::getId);
            stocks.forEach(ws -> {
                Optional.ofNullable(map.get(ws.getGoodsId())).ifPresent(goods -> ws.setGoodsName(goods.getName()));
            });
            slWarehouseVo.setTotalStock(totalStock);
        }
        slWarehouseVo.setStocks(stocks);
        slWarehouseVo.setAvailableAmount(slWarehouseAccount.getCashAmount().add(slWarehouseAccount.getWechatAmount()));
        return slWarehouseVo;
    }

    @Override
    public void accountEdit(WarehouseUpdateReq updateReq) {
        SlWarehouseAccount warehouseAccount = buildAccount(updateReq);
        slWarehouseAccountMapper.updateSlWarehouseAccount(warehouseAccount);
        //todo 异步修改仓库账户记录日志
    }

    @Override
    public void stockEdit(StockUpdateReq updateReq) {
        SlWarehouseStock slWarehouseStock = new SlWarehouseStock();
        BeanUtils.copyProperties(updateReq, slWarehouseStock);
        slWarehouseStockMapper.updateSlWarehouseStock(slWarehouseStock);
        //todo 异步修改仓库账户记录日志
    }

    private SlWarehouseAccount buildAccount(WarehouseUpdateReq updateReq) {
        SlWarehouseAccount slWarehouseAccount = new SlWarehouseAccount();
        BeanUtils.copyProperties(updateReq, slWarehouseAccount);
        return slWarehouseAccount;
    }

    private void compareAndRecordLog(List<SlWarehouseStock> oldStocks, List<StockUpdateReq> newStocks, Long houseId, Long operatorId) {
        // 创建旧数据映射表，便于快速查找
        Map<Long, BigDecimal> oldStockMap = StreamUtils.toMap(oldStocks, SlWarehouseStock::getId, SlWarehouseStock::getStock);

        // 遍历新数据，找出变化 没有给新增和删除库存的入口 不用考虑新增和删除
        for (StockUpdateReq newStock : newStocks) {
            Long id = newStock.getId();
            Long goodsId = newStock.getGoodsId();
            BigDecimal oldValue = oldStockMap.get(id);
            BigDecimal newValue = newStock.getStock();
            if (!oldValue.equals(newValue)) {
                // 库存数量发生变化
                BigDecimal changeValue = newValue.subtract(oldValue);
                createWarehouseLog(houseId, goodsId, oldValue, changeValue, newValue, operatorId, "库存数量发生变化");
            }
        }
    }

    private void createWarehouseLog(Long warehouseId, Long goodsId, BigDecimal beforeQuantity,
                                    BigDecimal changeQuantity, BigDecimal afterQuantity, Long operatorId, String reason) {
        SlWarehouseLog log = new SlWarehouseLog();
        log.setWarehouseId(warehouseId);
        log.setBussinessId(goodsId);
        log.setChangeBefore(beforeQuantity);
        log.setChange(changeQuantity);
        log.setChangeAfter(afterQuantity);
        log.setOperatorId(operatorId);
        log.setRemark(reason);
        slWarehouseLogMapper.insertSlWarehouseLog(log);
    }


    private List<SlWarehouseStock> buildStock(List<StockAddReq> stocks, Long houseId) {
        if (CollectionUtils.isEmpty(stocks)) {
            return Lists.newArrayList();
        }
        return stocks.stream().map(stock -> {
            SlWarehouseStock slWarehouseStock = new SlWarehouseStock();
            long stockId = IdUtil.getSnowflake().nextId();
            slWarehouseStock.setId(stockId);
            slWarehouseStock.setHouseId(houseId);
            slWarehouseStock.setGoodsId(stock.getGoodsId());
            slWarehouseStock.setStock(stock.getStock());
            return slWarehouseStock;
        }).collect(Collectors.toList());
    }
}
