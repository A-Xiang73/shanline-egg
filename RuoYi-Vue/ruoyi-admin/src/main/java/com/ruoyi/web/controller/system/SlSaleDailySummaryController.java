package com.ruoyi.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.page.SummaryPageQuery;
import com.ruoyi.system.domain.vo.SlSummaryStatisticsVo;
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
import com.ruoyi.system.domain.SlSaleDailySummary;
import com.ruoyi.system.service.ISlSaleDailySummaryService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 【请填写功能名称】Controller
 *
 * @author ruoyi
 * @date 2026-01-01
 */
@RestController
@RequestMapping("/system/summary")
public class SlSaleDailySummaryController extends BaseController {
    @Autowired
    private ISlSaleDailySummaryService slSaleDailySummaryService;

    /**
     * 查询员工日流水列表
     */
    @PreAuthorize("@ss.hasPermi('system:summary:list')")
    @PostMapping("/list")
    public TableDataInfo list(@RequestBody SummaryPageQuery query) {
        return slSaleDailySummaryService.pageList(query);
    }

    /**
     * 导出【员工日流水】列表
     */
    @PreAuthorize("@ss.hasPermi('system:summary:export')")
    @Log(title = "【到处员工日流水】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SlSaleDailySummary slSaleDailySummary) {
        List<SlSaleDailySummary> list = slSaleDailySummaryService.selectSlSaleDailySummaryList(slSaleDailySummary);
        ExcelUtil<SlSaleDailySummary> util = new ExcelUtil<SlSaleDailySummary>(SlSaleDailySummary.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【员工日流水】详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:summary:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(slSaleDailySummaryService.selectSlSaleDailySummaryById(id));
    }

    /**
     * 新增【员工日流水】
     */
    @PreAuthorize("@ss.hasPermi('system:summary:add')")
    @Log(title = "新增日卖出流水记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SlSaleDailySummary slSaleDailySummary) {
        return toAjax(slSaleDailySummaryService.insertSlSaleDailySummary(slSaleDailySummary));
    }

    /**
     * 修改【员工日流水】
     */
    @PreAuthorize("@ss.hasPermi('system:summary:edit')")
    @Log(title = "【员工日流水】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SlSaleDailySummary slSaleDailySummary) {
        return toAjax(slSaleDailySummaryService.updateSlSaleDailySummary(slSaleDailySummary));
    }

    /**
     * 删除【员工日流水】
     */
    @PreAuthorize("@ss.hasPermi('system:summary:remove')")
    @Log(title = "【员工日流水】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(slSaleDailySummaryService.deleteSlSaleDailySummaryByIds(ids));
    }

    @PreAuthorize("@ss.hasPermi('system:summary:statistics')")
    @Log(title = "员工日流水统计", businessType = BusinessType.OTHER)
    @PostMapping("/statistics")
    public AjaxResult statistics(@RequestBody SummaryPageQuery query) {

        SlSummaryStatisticsVo vo = slSaleDailySummaryService.statisticsAmount(query);
        return success(vo);
    }
}
