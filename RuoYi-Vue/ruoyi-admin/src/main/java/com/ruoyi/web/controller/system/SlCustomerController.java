package com.ruoyi.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.query.PageQuery;
import com.ruoyi.system.domain.query.req.BasePageQuery;
import com.ruoyi.system.domain.vo.StatisticsCustomerDataVo;
import com.ruoyi.system.domain.vo.StatisticsCustomerVo;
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
import com.ruoyi.system.domain.SlCustomer;
import com.ruoyi.system.service.ISlCustomerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 顾客Controller
 * 
 * @author axiang
 * @date 2026-01-11
 */
@RestController
@RequestMapping("/system/customer")
public class SlCustomerController extends BaseController
{
    @Autowired
    private ISlCustomerService slCustomerService;

    /**
     * 查询顾客列表
     */
    @PreAuthorize("@ss.hasPermi('system:customer:list')")
    @GetMapping("/list")
    public TableDataInfo list(SlCustomer slCustomer)
    {
        startPage();
        List<SlCustomer> list = slCustomerService.selectSlCustomerList(slCustomer);
        return getDataTable(list);
    }

    /**
     * 导出顾客列表
     */
    @PreAuthorize("@ss.hasPermi('system:customer:export')")
    @Log(title = "顾客", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SlCustomer slCustomer)
    {
        List<SlCustomer> list = slCustomerService.selectSlCustomerList(slCustomer);
        ExcelUtil<SlCustomer> util = new ExcelUtil<SlCustomer>(SlCustomer.class);
        util.exportExcel(response, list, "顾客数据");
    }
    /**
     * 导出顾客统计
     */
    @PreAuthorize("@ss.hasPermi('system:customer:statistics:export')")
    @Log(title = "顾客", businessType = BusinessType.EXPORT)
    @PostMapping("/statistics/export")
    public void statisticsExport(HttpServletResponse response, BasePageQuery query){
        query.setPageSize(99999);
        List<StatisticsCustomerVo> rows = slCustomerService.statisticsList(query).getRows();
        ExcelUtil<StatisticsCustomerVo> util = new ExcelUtil<StatisticsCustomerVo>(StatisticsCustomerVo.class);
        util.exportExcel(response, rows, "顾客统计数据");
    }

    /**
     * 获取顾客详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:customer:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(slCustomerService.selectSlCustomerById(id));
    }

    /**
     * 新增顾客
     */
    @PreAuthorize("@ss.hasPermi('system:customer:add')")
    @Log(title = "顾客", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SlCustomer slCustomer)
    {
        return toAjax(slCustomerService.insertSlCustomer(slCustomer));
    }

    /**
     * 修改顾客
     */
    @PreAuthorize("@ss.hasPermi('system:customer:edit')")
    @Log(title = "顾客", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SlCustomer slCustomer)
    {
        return toAjax(slCustomerService.updateSlCustomer(slCustomer));
    }

    /**
     * 删除顾客
     */
    @PreAuthorize("@ss.hasPermi('system:customer:remove')")
    @Log(title = "顾客", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(slCustomerService.deleteSlCustomerByIds(ids));
    }

    /**
     * 顾客统计信息列表
     */
    @PostMapping("/statistics/list")
    public TableDataInfo<StatisticsCustomerVo> statisticsList(@RequestBody BasePageQuery query)
    {
        return slCustomerService.statisticsList(query);
    }

    /**
     * 顾客统计信息列表
     */
    @PostMapping("/statistics/data/total")
    public AjaxResult statisticsTotal(@RequestBody BasePageQuery query)
    {
        query.setPageSize(99999);
        StatisticsCustomerDataVo statisticsCustomerVo = slCustomerService.statisticsTotal(query);
        return success(statisticsCustomerVo);
    }
}
