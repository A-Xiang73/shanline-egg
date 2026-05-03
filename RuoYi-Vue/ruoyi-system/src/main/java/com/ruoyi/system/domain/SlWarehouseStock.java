package com.ruoyi.system.domain;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 sl_warehouse_stock
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
public class SlWarehouseStock extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 记录id */
    @TableId(type = IdType.AUTO)
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /** 仓库id */
    @Excel(name = "仓库id")
    private Long houseId;

    /** 仓库名称 */
    @Excel(name = "仓库名称")
    private String houseName;

    /** 货物id */
    @Excel(name = "货物id")
    private Long goodsId;

    /** 仓库名称 */
    @Excel(name = "货物名称")
    private String goodsName;

    /** 库存数量 */
    @Excel(name = "库存数量")
    private BigDecimal stock;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public String getHouseName() {
        return houseName;
    }

    public void setHouseName(String houseName) {
        this.houseName = houseName;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public Long getId()
    {
        return id;
    }

    public void setHouseId(Long houseId) 
    {
        this.houseId = houseId;
    }

    public Long getHouseId() 
    {
        return houseId;
    }

    public void setGoodsId(Long goodsId) 
    {
        this.goodsId = goodsId;
    }

    public Long getGoodsId() 
    {
        return goodsId;
    }

    public void setStock(BigDecimal stock) 
    {
        this.stock = stock;
    }

    public BigDecimal getStock() 
    {
        return stock;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("houseId", getHouseId())
            .append("goodsId", getGoodsId())
            .append("stock", getStock())
            .toString();
    }
}
