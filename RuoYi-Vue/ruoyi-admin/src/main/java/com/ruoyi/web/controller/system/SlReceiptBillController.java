package com.ruoyi.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.SlReceiptSubmissionRecord;
import com.ruoyi.system.domain.page.BillPageQuery;
import com.ruoyi.system.domain.query.req.BillRecordQuery;
import com.ruoyi.system.domain.query.req.BillSettledReq;
import com.ruoyi.system.domain.query.req.IdsReq;
import com.ruoyi.system.domain.vo.BillGroupVo;
import com.ruoyi.system.domain.vo.SlReceiptBillStatisticsVo;
import com.ruoyi.system.domain.vo.SlReceiptBillVo;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.SlReceiptBill;
import com.ruoyi.system.service.ISlReceiptBillService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 收据单Controller
 *
 * @author axiang
 * @date 2026-01-11
 */
@RestController
@RequestMapping("/system/bill")
public class SlReceiptBillController extends BaseController {
    @Autowired
    private ISlReceiptBillService slReceiptBillService;

    /**
     * 查询收据单列表
     */
    @PreAuthorize("@ss.hasPermi('system:bill:list')")
    @PostMapping("/list")
    public TableDataInfo list(@RequestBody BillPageQuery query) {

        return slReceiptBillService.pageList(query);
    }

    /**
     * 导出收据单列表
     */
    @PreAuthorize("@ss.hasPermi('system:bill:export')")
    @Log(title = "收据单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BillPageQuery query) {
        query.setPageSize(9999);
        TableDataInfo<SlReceiptBillVo> dataInfo = slReceiptBillService.pageList(query);
        List<SlReceiptBillVo> rows = dataInfo.getRows();
        ExcelUtil<SlReceiptBillVo> util = new ExcelUtil<SlReceiptBillVo>(SlReceiptBillVo.class);
        util.exportExcel(response, rows, "收据单数据");
    }

    /**
     * 获取收据单详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:bill:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(slReceiptBillService.selectSlReceiptBillById(id));
    }

    /**
     * 新增收据单
     */
    @PreAuthorize("@ss.hasPermi('system:bill:add')")
    @Log(title = "收据单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SlReceiptBill slReceiptBill) {
        return toAjax(slReceiptBillService.insertSlReceiptBill(slReceiptBill));
    }

    /**
     * 修改收据单
     */
    @PreAuthorize("@ss.hasPermi('system:bill:edit')")
    @Log(title = "收据单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SlReceiptBill slReceiptBill) {
        return toAjax(slReceiptBillService.updateSlReceiptBill(slReceiptBill));
    }

    /**
     * 删除收据单
     */
    @PreAuthorize("@ss.hasPermi('system:bill:remove')")
    @Log(title = "收据单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(slReceiptBillService.deleteSlReceiptBillByIds(ids));
    }

    /**
     * 统计单据数据
     */
    @PreAuthorize("@ss.hasPermi('system:bill:statistics')")
    @PostMapping("/statistics")
    public AjaxResult statistics(@RequestBody BillPageQuery query) {
        SlReceiptBillStatisticsVo vo = slReceiptBillService.statisticsAmountAndCount(query);
        return success(vo);
    }

    /**
     * 批量交票功能
     */
    @PreAuthorize("@ss.hasPermi('system:bill:batchDeliver')")
    @PostMapping("/batchDeliver")
    public AjaxResult batchDeliver(@RequestBody IdsReq req) {
        return slReceiptBillService.batchDeliver(req);
    }

    /**
     * 批量结算功能
     */
    @PreAuthorize("@ss.hasPermi('system:bill:batchSettle')")
    @PostMapping("/batchSettle")
    public AjaxResult batchSettle(@RequestBody BillSettledReq req) {
        slReceiptBillService.batchSettle(req);
        return success();
    }

    /**
     * 交票记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:bill:deliver:list')")
    @PostMapping("/deliverList")
    public TableDataInfo deliverList(@RequestBody BillRecordQuery query) {

        return slReceiptBillService.deliverList(query);
    }

    /**
     * 交票分组详情
     */
    @PreAuthorize("@ss.hasPermi('system:bill:deliver:group')")
    @GetMapping("/deliverGroup/{recordId}")
    public AjaxResult deliverGroup(@PathVariable Long recordId) {
        List<BillGroupVo> vos = slReceiptBillService.deliverGroup(recordId);
        return success(vos);
    }
}
