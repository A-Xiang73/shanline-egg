package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.SlWarehouse;
import com.ruoyi.system.domain.query.req.StockUpdateReq;
import com.ruoyi.system.domain.query.req.WarehouseAddReq;
import com.ruoyi.system.domain.query.req.WarehouseQueryReq;
import com.ruoyi.system.domain.query.req.WarehouseUpdateReq;
import com.ruoyi.system.domain.vo.SlWarehouseVo;
import com.ruoyi.system.service.ISlWarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 【请填写功能名称】Controller
 * 
 * @author ruoyi
 * @date 2026-01-01
 */
@RestController
@RequestMapping("/system/warehouse")
public class SlWarehouseController extends BaseController
{
    @Autowired
    private ISlWarehouseService slWarehouseService;

    /**
     * 查询【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:warehouse:list')")
    @GetMapping("/list")
    public TableDataInfo list(WarehouseQueryReq req)
    {
        return slWarehouseService.pageList(req);
    }

//    /**
//     * 查询仓库列表信息
//     */
//    @PreAuthorize("@ss.hasPermi('system:warehouse:list')")
//    @PostMapping("/list")
//    public TableDataInfo pageList(SlWarehouse slWarehouse)
//    {
//        return slWarehouseService.pageList(slWarehouse);
//    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:warehouse:export')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SlWarehouse slWarehouse)
    {
        List<SlWarehouse> list = slWarehouseService.selectSlWarehouseList(slWarehouse);
        ExcelUtil<SlWarehouse> util = new ExcelUtil<SlWarehouse>(SlWarehouse.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取获取仓库详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:warehouse:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        SlWarehouseVo slWarehouse = slWarehouseService.detail(id);
        return success(slWarehouse);
    }

//    /**
//     * 新增【请填写功能名称】
//     */
//    @PreAuthorize("@ss.hasPermi('system:warehouse:add')")
//    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
//    @PostMapping
//    public AjaxResult add(@RequestBody SlWarehouse slWarehouse)
//    {
//        return toAjax(slWarehouseService.insertSlWarehouse(slWarehouse));
//    }

    @PreAuthorize("@ss.hasPermi('system:warehouse:add')")
    @Log(title = "新增仓库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult addWarehouse(@RequestBody WarehouseAddReq req)
    {
        slWarehouseService.addWarehouse(req);
        return success();
    }

    /**
     * 修改【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:warehouse:edit')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SlWarehouse slWarehouse)
    {
        return toAjax(slWarehouseService.updateSlWarehouse(slWarehouse));
    }

    /**
     * 删除【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:warehouse:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(slWarehouseService.deleteSlWarehouseByIds(ids));
    }

    /**
     * 修改仓库账户
     */
    @PreAuthorize("@ss.hasPermi('system:warehouse:account:edit')")
    @Log(title = "修改仓库账户", businessType = BusinessType.UPDATE)
    @PostMapping("/account/edit")
    public AjaxResult accountEdit(@RequestBody WarehouseUpdateReq updateReq){
        slWarehouseService.accountEdit(updateReq);
        return success();
    }

    /**
     * 修改从仓库库存
     */
    @PreAuthorize("@ss.hasPermi('system:warehouse:stock:edit')")
    @Log(title = "修改仓库库存", businessType = BusinessType.UPDATE)
    @PostMapping("/stock/edit")
    public AjaxResult stockEdit(@RequestBody StockUpdateReq updateReq){
        slWarehouseService.stockEdit(updateReq);
        return success();
    }


}
