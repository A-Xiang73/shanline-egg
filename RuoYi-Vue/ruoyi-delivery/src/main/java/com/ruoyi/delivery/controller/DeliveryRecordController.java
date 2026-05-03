package com.ruoyi.delivery.controller;

import java.math.BigDecimal;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.delivery.domain.DeliveryRecord;
import com.ruoyi.delivery.domain.dto.DeliveryRecordCreateDto;
import com.ruoyi.delivery.domain.dto.DeliveryRecordUpdateDto;
import com.ruoyi.delivery.domain.vo.DeliveryRecordVo;
import com.ruoyi.delivery.domain.vo.DeliverySettleVo;
import com.ruoyi.delivery.domain.dto.SaleDailySummaryQueryDto;
import com.ruoyi.delivery.domain.vo.SaleDailySummaryDetailVo;
import com.ruoyi.delivery.domain.vo.SaleDailySummaryVo;
import com.ruoyi.delivery.mapper.SaleDailySummaryMapper;
import com.ruoyi.delivery.service.IDeliveryRecordService;
import com.ruoyi.delivery.service.ISaleDailySummaryService;
import com.ruoyi.framework.web.service.TokenService;

@RestController
@RequestMapping("/delivery/records")
public class DeliveryRecordController extends BaseController
{
    @Autowired
    private IDeliveryRecordService deliveryRecordService;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private ISaleDailySummaryService saleDailySummaryService;

    @Autowired
    private SaleDailySummaryMapper saleDailySummaryMapper;

    @Log(title = "配送流水", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody DeliveryRecordCreateDto dto, HttpServletRequest request)
    {
        LoginUser loginUser = tokenService.getLoginUser(request);
        Long userId = loginUser == null ? SecurityUtils.getUserId() : loginUser.getUserId();
        String regionCode = loginUser == null || loginUser.getUser() == null ? null : loginUser.getUser().getRegionCode();
        DeliveryRecordVo vo = deliveryRecordService.create(dto, userId, regionCode);
        return success(vo);
    }

    @Log(title = "配送流水结算", businessType = BusinessType.INSERT)
    @PostMapping("/settle")
    public AjaxResult settle(HttpServletRequest request, @RequestParam(required = false) Long userId, @RequestParam(required = false) String userName,
                             @RequestParam(required = false) BigDecimal outWeight, @RequestParam(required = false) BigDecimal inWeight)
    {
        LoginUser loginUser = tokenService.getLoginUser(request);
        Long realUserId = loginUser == null ? (userId == null ? SecurityUtils.getUserId() : userId) : loginUser.getUserId();
        String realUserName = loginUser == null ? userName : loginUser.getUsername();
        String regionCode = loginUser == null || loginUser.getUser() == null ? null : loginUser.getUser().getRegionCode();
        DeliverySettleVo vo = deliveryRecordService.settleCurrentUser(realUserId, realUserName, regionCode, outWeight, inWeight);
        return success(vo);
    }

    @Log(title = "配送流水", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}")
    public AjaxResult edit(@PathVariable Long id, @Validated @RequestBody DeliveryRecordUpdateDto dto, HttpServletRequest request)
    {
        LoginUser loginUser = tokenService.getLoginUser(request);
        Long userId = loginUser == null ? SecurityUtils.getUserId() : loginUser.getUserId();
        return toAjax(deliveryRecordService.update(id, dto, userId));
    }

    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Long id)
    {
        DeliveryRecordVo vo = deliveryRecordService.selectById(id);
        return success(vo);
    }

    @GetMapping("/summaries/{id}")
    public AjaxResult summaryDetail(@PathVariable Long id)
    {
        SaleDailySummaryDetailVo vo = saleDailySummaryService.selectDetailById(id);
        return success(vo);
    }

    @GetMapping("/list")
    public AjaxResult list(DeliveryRecord filter)
    {
        Long userId = getUserId();
        boolean admin = SecurityUtils.isAdmin(userId);
        List<DeliveryRecordVo> list = deliveryRecordService.selectList(filter, userId, admin);
        return success(list);
    }

    @GetMapping("/summaries")
    public AjaxResult summaries(SaleDailySummaryQueryDto query)
    {
        List<SaleDailySummaryVo> list = saleDailySummaryMapper.selectSummaryList(query);
        return success(list);
    }

    @Log(title = "配送流水", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult remove(@PathVariable Long id)
    {
        return toAjax(deliveryRecordService.softDelete(id));
    }
}
