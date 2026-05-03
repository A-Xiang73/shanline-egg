package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 收据单对象 sl_receipt_bill
 * 
 * @author axiang
 * @date 2026-01-11
 */
public class SlReceiptBill extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键
 */
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /** 日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期",sort = 0, width = 30, dateFormat = "yyyy-MM-dd")
    private Date date;

    /** 收据编号 */
    @Excel(name = "收据编号",sort = 98)
    private String receiptNo;

    /** 开票人id */
    private Long invoiceUserId;

    /** 客户id */
    private Long customerId;

    /** 地区码 */
    private String regionCode;

    /** 金额 */
    @Excel(name = "金额",sort = 6)
    private BigDecimal amount;

    /** 0收单1退单 */
    private Integer receiptType;

    /** 0未消1已消3部分消 */
    private Integer status;

    /** 图片 */
    @Excel(name = "图片",sort = 99)
    private String img;

    /** 票数 */
    @Excel(name = "票数",sort = 5)
    @TableField("ticket_count")
    private Integer ticketCount;

    /**
     * 交票時間
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交票時間",sort = 1, width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDate outTicketTime;

    public SlReceiptBill() {
    }

    public SlReceiptBill(Long id, Date date, String receiptNo, Long invoiceUserId, Long customerId, BigDecimal amount, Integer receiptType, Integer status, String img, Integer ticketCount) {
        this.id = id;
        this.date = date;
        this.receiptNo = receiptNo;
        this.invoiceUserId = invoiceUserId;
        this.customerId = customerId;
        this.amount = amount;
        this.receiptType = receiptType;
        this.status = status;
        this.img = img;
        this.ticketCount = ticketCount;
    }



    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setDate(Date date) 
    {
        this.date = date;
    }

    public Date getDate() 
    {
        return date;
    }

    public void setReceiptNo(String receiptNo) 
    {
        this.receiptNo = receiptNo;
    }

    public String getReceiptNo() 
    {
        return receiptNo;
    }

    public void setInvoiceUserId(Long invoiceUserId) 
    {
        this.invoiceUserId = invoiceUserId;
    }

    public Long getInvoiceUserId() 
    {
        return invoiceUserId;
    }

    public void setCustomerId(Long customerId) 
    {
        this.customerId = customerId;
    }

    public Long getCustomerId() 
    {
        return customerId;
    }

    public void setAmount(BigDecimal amount) 
    {
        this.amount = amount;
    }

    public BigDecimal getAmount() 
    {
        return amount;
    }

    public void setReceiptType(Integer receiptType)
    {
        this.receiptType = receiptType;
    }

    public Integer getReceiptType()
    {
        return receiptType;
    }

    public void setStatus(Integer status)
    {
        this.status = status;
    }

    public Integer getStatus()
    {
        return status;
    }

    public void setImg(String img) 
    {
        this.img = img;
    }

    public String getImg() 
    {
        return img;
    }

    public Integer getTicketCount() {
        return ticketCount;
    }

    public void setTicketCount(Integer ticketCount) {
        this.ticketCount = ticketCount;
    }

    public LocalDate getOutTicketTime() {
        return outTicketTime;
    }

    public void setOutTicketTime(LocalDate outTicketTime) {
        this.outTicketTime = outTicketTime;
    }

    public String getRegionCode() {
        return regionCode;
    }

    public void setRegionCode(String regionCode) {
        this.regionCode = regionCode;
    }
}
