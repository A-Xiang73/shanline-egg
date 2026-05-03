package com.ruoyi.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.SlRegion;
import com.ruoyi.system.service.ISlRegionService;
import com.ruoyi.common.utils.poi.ExcelUtil;

/**
 * 地区表Controller
 * 
 * @author axiang
 * @date 2026-01-11
 */
@RestController
@RequestMapping("/system/region")
public class SlRegionController extends BaseController
{
    @Autowired
    private ISlRegionService slRegionService;

    /**
     * 查询地区表列表
     */
    @PreAuthorize("@ss.hasPermi('system:region:list')")
    @GetMapping("/list")
    public AjaxResult list(SlRegion slRegion)
    {
        List<SlRegion> list = slRegionService.selectSlRegionList(slRegion);
        return success(list);
    }

    /**
     * 导出地区表列表
     */
    @PreAuthorize("@ss.hasPermi('system:region:export')")
    @Log(title = "地区表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SlRegion slRegion)
    {
        List<SlRegion> list = slRegionService.selectSlRegionList(slRegion);
        ExcelUtil<SlRegion> util = new ExcelUtil<SlRegion>(SlRegion.class);
        util.exportExcel(response, list, "地区表数据");
    }

    /**
     * 获取地区表详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:region:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(slRegionService.selectSlRegionById(id));
    }

    /**
     * 新增地区表
     */
    @PreAuthorize("@ss.hasPermi('system:region:add')")
    @Log(title = "地区表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SlRegion slRegion)
    {
        return toAjax(slRegionService.insertSlRegion(slRegion));
    }

    /**
     * 修改地区表
     */
    @PreAuthorize("@ss.hasPermi('system:region:edit')")
    @Log(title = "地区表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SlRegion slRegion)
    {
        return toAjax(slRegionService.updateSlRegion(slRegion));
    }

    /**
     * 删除地区表
     */
    @PreAuthorize("@ss.hasPermi('system:region:remove')")
    @Log(title = "地区表", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(slRegionService.deleteSlRegionByIds(ids));
    }
}
