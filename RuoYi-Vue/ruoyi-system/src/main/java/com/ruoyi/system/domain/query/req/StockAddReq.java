package com.ruoyi.system.domain.query.req;

import com.ruoyi.system.domain.SlWarehouseStock;

import java.math.BigDecimal;
import java.util.List;

/**
 *库存添加
 */
public class StockAddReq {

    private Long houseId;

    private Long goodsId;

    private BigDecimal stock;

    public Long getHouseId() {
        return houseId;
    }

    public void setHouseId(Long houseId) {
        this.houseId = houseId;
    }

    public Long getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(Long goodsId) {
        this.goodsId = goodsId;
    }

    public BigDecimal getStock() {
        return stock;
    }

    public void setStock(BigDecimal stock) {
        this.stock = stock;
    }
}
