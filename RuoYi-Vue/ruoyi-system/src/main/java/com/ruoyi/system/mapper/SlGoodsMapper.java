package com.ruoyi.system.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.system.domain.SlGoods;
import org.apache.ibatis.annotations.Param;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
public interface SlGoodsMapper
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
     * 删除【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSlGoodsById(Long id);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSlGoodsByIds(Long[] ids);

    List<SlGoods> selectBatchIds(@Param("ids") List<Long> ids);
}
