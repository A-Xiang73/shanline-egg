package com.ruoyi.system.service.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import cn.hutool.core.util.IdUtil;
import com.ruoyi.common.utils.stream.StreamUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.system.domain.SlGoods;
import com.ruoyi.system.domain.SlWarehouse;
import com.ruoyi.system.service.ISlGoodsService;
import com.ruoyi.system.service.ISlWarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SlWarehouseStockMapper;
import com.ruoyi.system.domain.SlWarehouseStock;
import com.ruoyi.system.service.ISlWarehouseStockService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
@Service
public class SlWarehouseStockServiceImpl implements ISlWarehouseStockService 
{
    @Autowired
    private SlWarehouseStockMapper slWarehouseStockMapper;
    @Autowired
    private ISlWarehouseService iSlWarehouseService;
    @Autowired
    private ISlGoodsService iSlGoodsService;

    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public SlWarehouseStock selectSlWarehouseStockById(Long id)
    {
        return slWarehouseStockMapper.selectSlWarehouseStockById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param slWarehouseStock 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<SlWarehouseStock> selectSlWarehouseStockList(SlWarehouseStock slWarehouseStock)
    {
        List<SlWarehouseStock> slWarehouseStocks = slWarehouseStockMapper.selectSlWarehouseStockList(slWarehouseStock);
        List<Long> houseIds = StreamUtils.toList(slWarehouseStocks, SlWarehouseStock::getHouseId);
        List<Long> goodsIds = StreamUtils.toList(slWarehouseStocks, SlWarehouseStock::getGoodsId);
        List<SlWarehouse> slWarehouses =iSlWarehouseService.selectByIds(houseIds);
        Map<Long, String> houseMap = StreamUtils.toMap(slWarehouses, SlWarehouse::getId, SlWarehouse::getName);
        List<SlGoods> slGoods = iSlGoodsService.selectByIds(goodsIds);
        Map<Long, String> goodsMap = StreamUtils.toMap(slGoods, SlGoods::getId, SlGoods::getName);
        slWarehouseStocks.forEach(ws -> {
            ws.setHouseName(houseMap.get(ws.getHouseId()));
            ws.setGoodsName(goodsMap.get(ws.getGoodsId()));
        });
        return slWarehouseStocks;
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param slWarehouseStock 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertSlWarehouseStock(SlWarehouseStock slWarehouseStock)
    {
        SlWarehouseStock stock = slWarehouseStockMapper.selectByWarehouseIdAndGoodsId(slWarehouseStock.getHouseId(), slWarehouseStock.getGoodsId());
        if (stock != null){
            stock.setStock(stock.getStock().add(slWarehouseStock.getStock()));
            return slWarehouseStockMapper.updateSlWarehouseStock(stock);
        }else {
            slWarehouseStock.setId(IdUtil.getSnowflake().nextId());
            return slWarehouseStockMapper.insertSlWarehouseStock(slWarehouseStock);
        }
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param slWarehouseStock 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateSlWarehouseStock(SlWarehouseStock slWarehouseStock)
    {
        return slWarehouseStockMapper.updateSlWarehouseStock(slWarehouseStock);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSlWarehouseStockByIds(Long[] ids)
    {
        return slWarehouseStockMapper.deleteSlWarehouseStockByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSlWarehouseStockById(Long id)
    {
        return slWarehouseStockMapper.deleteSlWarehouseStockById(id);
    }
}
