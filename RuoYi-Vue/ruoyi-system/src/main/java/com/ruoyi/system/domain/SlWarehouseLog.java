package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 仓库日志对象 sl_warehouse_log
 *
 * @author ruoyi
 * @date 2026-01-18
 */
public class SlWarehouseLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 日志时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日志时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date logTime;

    /** 仓库id */
    @Excel(name = "仓库id")
    private Long warehouseId;

    /** 变动类型 */
    @Excel(name = "变动类型")
    private Long changeType;

    /** 变动前值 */
    @Excel(name = "变动前值")
    private BigDecimal changeBefore;

    /** 变动量 */
    @Excel(name = "变动量")
    private BigDecimal change;

    /** 变动后值 */
    @Excel(name = "变动后值")
    private BigDecimal changeAfter;

    /** 业务id */
    @Excel(name = "业务id")
    private Long bussinessId;

    /** 操作人id */
    @Excel(name = "操作人id")
    private Long operatorId;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setLogTime(Date logTime)
    {
        this.logTime = logTime;
    }

    public Date getLogTime()
    {
        return logTime;
    }

    public void setWarehouseId(Long warehouseId)
    {
        this.warehouseId = warehouseId;
    }

    public Long getWarehouseId()
    {
        return warehouseId;
    }

    public void setChangeType(Long changeType)
    {
        this.changeType = changeType;
    }

    public Long getChangeType()
    {
        return changeType;
    }

    public void setChangeBefore(BigDecimal changeBefore)
    {
        this.changeBefore = changeBefore;
    }

    public BigDecimal getChangeBefore()
    {
        return changeBefore;
    }

    public void setChange(BigDecimal change)
    {
        this.change = change;
    }

    public BigDecimal getChange()
    {
        return change;
    }

    public void setChangeAfter(BigDecimal changeAfter)
    {
        this.changeAfter = changeAfter;
    }

    public BigDecimal getChangeAfter()
    {
        return changeAfter;
    }

    public void setBussinessId(Long bussinessId)
    {
        this.bussinessId = bussinessId;
    }

    public Long getBussinessId()
    {
        return bussinessId;
    }

    public void setOperatorId(Long operatorId)
    {
        this.operatorId = operatorId;
    }

    public Long getOperatorId()
    {
        return operatorId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("logTime", getLogTime())
                .append("warehouseId", getWarehouseId())
                .append("changeType", getChangeType())
                .append("changeBefore", getChangeBefore())
                .append("change", getChange())
                .append("changeAfter", getChangeAfter())
                .append("bussinessId", getBussinessId())
                .append("operatorId", getOperatorId())
                .append("createTime", getCreateTime())
                .append("createBy", getCreateBy())
                .append("remark", getRemark())
                .toString();
    }
}
