package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 交票记录统计对象 sl_receipt_submission_record
 *
 * @author ruoyi
 * @date 2026-01-19
 */
public class SlReceiptSubmissionRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 交票日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交票日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date recordDate;

    /** 票据ID列表(JSON格式存储) */
    @Excel(name = "票据ID列表(JSON格式存储)")
    private String receiptIds;

    /** 交票张数 */
    @Excel(name = "交票张数")
    private Integer receiptCount;

    /** 总金额 */
    @Excel(name = "总金额")
    private BigDecimal totalAmount;

    /** 结算票据数量 */
    @Excel(name = "结算票据数量")
    private Integer settledCount;

    /** 结算金额 */
    //不是表字段
    private BigDecimal settledAmount;

    /** 操作员ID */
    @Excel(name = "操作员ID")
    private Long operatorId;

    private String operatorName;

    /** 状态: 1-交票 2-结算 */
    @Excel(name = "状态: 1-交票 2-结算")
    private Integer status;

    private String statusName;

    private String desc;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setRecordDate(Date recordDate)
    {
        this.recordDate = recordDate;
    }

    public Date getRecordDate()
    {
        return recordDate;
    }

    public void setReceiptIds(String receiptIds)
    {
        this.receiptIds = receiptIds;
    }

    public String getReceiptIds()
    {
        return receiptIds;
    }

    public void setTotalAmount(BigDecimal totalAmount)
    {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount()
    {
        return totalAmount;
    }

    public void setOperatorId(Long operatorId)
    {
        this.operatorId = operatorId;
    }

    public Long getOperatorId()
    {
        return operatorId;
    }

    public void setStatus(Integer status)
    {
        this.status = status;
    }

    public Integer getStatus()
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("recordDate", getRecordDate())
                .append("receiptIds", getReceiptIds())
                .append("receiptCount", getReceiptCount())
                .append("totalAmount", getTotalAmount())
                .append("operatorId", getOperatorId())
                .append("remark", getRemark())
                .append("status", getStatus())
                .append("createTime", getCreateTime())
                .toString();
    }

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    public BigDecimal getSettledAmount() {
        return settledAmount;
    }

    public void setSettledAmount(BigDecimal settledAmount) {
        this.settledAmount = settledAmount;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public Integer getReceiptCount() {
        return receiptCount;
    }

    public void setReceiptCount(Integer receiptCount) {
        this.receiptCount = receiptCount;
    }

    public Integer getSettledCount() {
        return settledCount;
    }

    public void setSettledCount(Integer settledCount) {
        this.settledCount = settledCount;
    }
}
