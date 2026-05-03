package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.TreeEntity;

import java.util.List;

/**
 * 地区表对象 sl_region
 * 
 * @author axiang
 * @date 2026-01-11
 */
public class SlRegion
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 地区码 */
    @Excel(name = "地区码")
    private String code;

    /** 父id */
    @Excel(name = "父id")
    private String parentCode;

    /** 区域名称 */
    @Excel(name = "区域名称")
    private String name;

    /** 区域级别 */
    @Excel(name = "区域级别")
    private Long level;

    private List<SlRegion> children;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setCode(String code) 
    {
        this.code = code;
    }

    public String getCode() 
    {
        return code;
    }

    public void setParentCode(String parentCode) 
    {
        this.parentCode = parentCode;
    }

    public String getParentCode() 
    {
        return parentCode;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setLevel(Long level) 
    {
        this.level = level;
    }

    public Long getLevel() 
    {
        return level;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("code", getCode())
            .append("parentCode", getParentCode())
            .append("name", getName())
            .append("level", getLevel())
            .toString();
    }

    public List<SlRegion> getChildren() {
        return children;
    }

    public void setChildren(List<SlRegion> children) {
        this.children = children;
    }
}
