package com.ruoyi.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 顾客对象 sl_customer
 * 
 * @author axiang
 * @date 2026-01-11
 */
public class SlCustomer extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 顾客id */
    @TableId(type = IdType.AUTO)
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /** 顾客名称 */
    @Excel(name = "顾客名称")
    private String name;

    /** 联系电话 */
    @Excel(name = "联系电话")
    private String phone;

    /** 负责人id */
    @Excel(name = "负责人id")
    private Long responsibleUserId;

    @Excel(name = "负责人名称")
    private String responsibleUserName;

    /** 详细地址 */
    @Excel(name = "详细地址")
    private String address;

    /** 区域码 */
    @Excel(name = "区域码")
    private String regionCode;

    /** 区域名称 */
    @Excel(name = "区域名称")
    private String regionName;

    /** 城市 */
    @Excel(name = "城市")
    private String city;

    /** 状态1在卖2未上3未卖 */
    @Excel(name = "状态1在卖2未上3未卖")
    private Integer status;

    /** 状态名称 */
    @Excel(name = "状态名称")
    private String statusName;

    /** 结款方式和地点 */
    @Excel(name = "结款方式和地点")
    private String payWayAddress;


    public String getResponsibleUserName() {
        return responsibleUserName;
    }

    public void setResponsibleUserName(String responsibleUserName) {
        this.responsibleUserName = responsibleUserName;
    }

    public String getRegionName() {
        return regionName;
    }

    public void setRegionName(String regionName) {
        this.regionName = regionName;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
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

    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }

    public void setResponsibleUserId(Long responsibleUserId) 
    {
        this.responsibleUserId = responsibleUserId;
    }

    public Long getResponsibleUserId() 
    {
        return responsibleUserId;
    }

    public void setAddress(String address) 
    {
        this.address = address;
    }

    public String getAddress() 
    {
        return address;
    }

    public void setRegionCode(String regionCode) 
    {
        this.regionCode = regionCode;
    }

    public String getRegionCode() 
    {
        return regionCode;
    }

    public void setCity(String city) 
    {
        this.city = city;
    }

    public String getCity() 
    {
        return city;
    }

    public void setStatus(Integer status)
    {
        this.status = status;
    }

    public Integer getStatus()
    {
        return status;
    }

    public void setPayWayAddress(String payWayAddress) 
    {
        this.payWayAddress = payWayAddress;
    }

    public String getPayWayAddress() 
    {
        return payWayAddress;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("phone", getPhone())
            .append("responsibleUserId", getResponsibleUserId())
            .append("address", getAddress())
            .append("regionCode", getRegionCode())
            .append("city", getCity())
            .append("status", getStatus())
            .append("payWayAddress", getPayWayAddress())
            .append("remark", getRemark())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("createBy", getCreateBy())
            .append("updateBy", getUpdateBy())
            .toString();
    }
}
