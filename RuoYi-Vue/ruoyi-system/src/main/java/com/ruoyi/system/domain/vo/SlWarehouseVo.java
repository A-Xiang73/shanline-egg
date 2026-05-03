package com.ruoyi.system.domain.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.system.domain.SlWarehouse;
import com.ruoyi.system.domain.SlWarehouseStock;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.List;

/**
 * 【请填写功能名称】对象 sl_warehouse
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
public class SlWarehouseVo extends SlWarehouse
{
    /** 可用总金额 */
    @Excel(name = "可使用的金额")
    private BigDecimal availableAmount;
    /**现金金额 */
    @Excel(name = "现金金额")
    private BigDecimal cashAmount;
    /** 微信金额 */
    @Excel(name = "微信金额")
    private BigDecimal wechatAmount;
    /** 票数  */
    @Excel(name = "票数 ")
    private Integer ticketCount;
    /** 票据金额 */
    @Excel(name = "票据金额")
    private BigDecimal ticketAmount;
    /** 库存总数量
     */
    @Excel(name = "总库存")
    private BigDecimal totalStock;

    /** 商品库存 */
    @Excel(name = "商品库存")
    private List<SlWarehouseStock> stocks;

    public BigDecimal getAvailableAmount() {
        return availableAmount;
    }

    public void setAvailableAmount(BigDecimal availableAmount) {
        this.availableAmount = availableAmount;
    }

    public BigDecimal getCashAmount() {
        return cashAmount;
    }

    public void setCashAmount(BigDecimal cashAmount) {
        this.cashAmount = cashAmount;
    }

    public BigDecimal getWechatAmount() {
        return wechatAmount;
    }

    public void setWechatAmount(BigDecimal wechatAmount) {
        this.wechatAmount = wechatAmount;
    }

    public Integer getTicketCount() {
        return ticketCount;
    }

    public void setTicketCount(Integer ticketCount) {
        this.ticketCount = ticketCount;
    }

    public BigDecimal getTicketAmount() {
        return ticketAmount;
    }

    public void setTicketAmount(BigDecimal ticketAmount) {
        this.ticketAmount = ticketAmount;
    }


    public List<SlWarehouseStock> getStocks() {
        return stocks;
    }

    public void setStocks(List<SlWarehouseStock> stocks) {
        this.stocks = stocks;
    }

    public BigDecimal getTotalStock() {
        return totalStock;
    }

    public void setTotalStock(BigDecimal totalStock) {
        this.totalStock = totalStock;
    }
}
