package com.ruoyi.system.service.impl;

import com.ruoyi.system.domain.SlRegion;
import com.ruoyi.system.mapper.SlRegionMapper;
import com.ruoyi.system.service.ISlRegionService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 地区表Service业务层处理
 * 
 * @author axiang
 * @date 2026-01-11
 */
@Service
public class SlRegionServiceImpl implements ISlRegionService 
{
    @Autowired
    private SlRegionMapper slRegionMapper;

    /**
     * 查询地区表
     * 
     * @param id 地区表主键
     * @return 地区表
     */
    @Override
    public SlRegion selectSlRegionById(Long id)
    {
        return slRegionMapper.selectSlRegionById(id);
    }

    /**
     * 查询地区表列表
     * 
     * @param slRegion 地区表
     * @return 地区表
     */
    @Override
    public List<SlRegion> selectSlRegionList(SlRegion slRegion) {
        List<SlRegion> regions = slRegionMapper.selectSlRegionList(slRegion);
        List<SlRegion> tree = buildRegionTree(regions);
        return tree;
    }

    public List<SlRegion> buildRegionTree(List<SlRegion> regions) {
        if (regions == null || regions.isEmpty()) {
            return new ArrayList<>();
        }

        // 创建 Map 用于快速查找节点
        Map<String, SlRegion> nodeMap = new HashMap<>();
        List<SlRegion> rootNodes = new ArrayList<>();

        // 首先将所有节点放入 Map（需要转换为VO）
        for (SlRegion region : regions) {
            SlRegion regionVo = new SlRegion();
            BeanUtils.copyProperties(region, regionVo);
            nodeMap.put(region.getCode(), regionVo);
        }

        // 构建父子关系
        for (SlRegion region : regions) {
            String parentCode = region.getParentCode();
            SlRegion regionVo = nodeMap.get(region.getCode());

            if (parentCode == null || parentCode.isEmpty() || "0".equals(parentCode)) {
                // 根节点
                rootNodes.add(regionVo);
            } else {
                // 查找父节点
                SlRegion parentNode = nodeMap.get(parentCode);
                if (parentNode != null) {
                    // 初始化子节点列表
                    if (parentNode.getChildren() == null) {
                        parentNode.setChildren(new ArrayList<>());
                    }
                    parentNode.getChildren().add(regionVo);
                }
            }
        }

        return rootNodes;
    }



    /**
     * 新增地区表
     * 
     * @param slRegion 地区表
     * @return 结果
     */
    @Override
    public int insertSlRegion(SlRegion slRegion)
    {
        return slRegionMapper.insertSlRegion(slRegion);
    }

    /**
     * 修改地区表
     * 
     * @param slRegion 地区表
     * @return 结果
     */
    @Override
    public int updateSlRegion(SlRegion slRegion)
    {
        return slRegionMapper.updateSlRegion(slRegion);
    }

    /**
     * 批量删除地区表
     * 
     * @param ids 需要删除的地区表主键
     * @return 结果
     */
    @Override
    public int deleteSlRegionByIds(Long[] ids)
    {
        return slRegionMapper.deleteSlRegionByIds(ids);
    }

    /**
     * 删除地区表信息
     * 
     * @param id 地区表主键
     * @return 结果
     */
    @Override
    public int deleteSlRegionById(Long id)
    {
        return slRegionMapper.deleteSlRegionById(id);
    }
}
