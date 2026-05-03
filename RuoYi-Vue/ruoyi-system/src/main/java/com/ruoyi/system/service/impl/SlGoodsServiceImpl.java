package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SlGoodsMapper;
import com.ruoyi.system.domain.SlGoods;
import com.ruoyi.system.service.ISlGoodsService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
@Service
public class SlGoodsServiceImpl implements ISlGoodsService 
{
    @Autowired
    private SlGoodsMapper slGoodsMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public SlGoods selectSlGoodsById(Long id)
    {
        return slGoodsMapper.selectSlGoodsById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param slGoods 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<SlGoods> selectSlGoodsList(SlGoods slGoods)
    {
        return slGoodsMapper.selectSlGoodsList(slGoods);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param slGoods 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertSlGoods(SlGoods slGoods)
    {
        return slGoodsMapper.insertSlGoods(slGoods);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param slGoods 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateSlGoods(SlGoods slGoods)
    {
        return slGoodsMapper.updateSlGoods(slGoods);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSlGoodsByIds(Long[] ids)
    {
        return slGoodsMapper.deleteSlGoodsByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSlGoodsById(Long id)
    {
        return slGoodsMapper.deleteSlGoodsById(id);
    }

    @Override
    public List<SlGoods> selectByIds(List<Long> goodsIds) {

        return slGoodsMapper.selectBatchIds(goodsIds);
    }
}
