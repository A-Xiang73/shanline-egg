package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.SlGoods;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
public interface ISlGoodsService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SlGoods selectSlGoodsById(Long id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param slGoods 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SlGoods> selectSlGoodsList(SlGoods slGoods);

    /**
     * 新增【请填写功能名称】
     * 
     * @param slGoods 【请填写功能名称】
     * @return 结果
     */
    public int insertSlGoods(SlGoods slGoods);

    /**
     * 修改【请填写功能名称】
     * 
     * @param slGoods 【请填写功能名称】
     * @return 结果
     */
    public int updateSlGoods(SlGoods slGoods);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteSlGoodsByIds(Long[] ids);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSlGoodsById(Long id);

    /**
     * 根据id查询商品信息
     * @param goodsIds
     * @return
     */
    List<SlGoods> selectByIds(List<Long> goodsIds);
}
