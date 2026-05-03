package com.ruoyi.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 sl_warehouse
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
@TableName("sl_warehouse")
public class SlWarehouse extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    @TableId(type=IdType.AUTO)
    /** 记录id */
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /** 仓库名称 */
    @Excel(name = "仓库名称")
    private String name;

    /** 仓库状态 0停用 1启用 */
    @Excel(name = "仓库状态 0停用 1启用")
    private String status;

    /** 仓库管理者 */
    @Excel(name = "仓库管理者")
    private Long managerId;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getManagerId() {
        return managerId;
    }

    public void setManagerId(Long managerId) {
        this.managerId = managerId;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .toString();
    }
}
