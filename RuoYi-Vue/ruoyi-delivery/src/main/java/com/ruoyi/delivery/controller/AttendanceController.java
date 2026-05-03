package com.ruoyi.delivery.controller;

import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.delivery.domain.AttendanceRecord;
import com.ruoyi.delivery.domain.vo.AttendanceHistoryVo;
import com.ruoyi.delivery.domain.vo.AttendanceMakeupRequestVo;
import com.ruoyi.delivery.domain.vo.AttendanceTodayVo;
import com.ruoyi.delivery.service.IAttendanceRecordService;
import com.ruoyi.framework.web.service.TokenService;

@RestController
@RequestMapping("/attendance")
public class AttendanceController extends BaseController
{
    @Autowired
    private IAttendanceRecordService attendanceRecordService;

    @Autowired
    private TokenService tokenService;

    @GetMapping("/today")
    public AjaxResult today(HttpServletRequest request)
    {
        LoginUser loginUser = tokenService.getLoginUser(request);
        Long userId = loginUser == null ? SecurityUtils.getUserId() : loginUser.getUserId();
        AttendanceTodayVo vo = attendanceRecordService.getTodayStatus(userId);
        return success(vo);
    }

    @PostMapping("/sign-in")
    public AjaxResult signIn(HttpServletRequest request)
    {
        LoginUser loginUser = tokenService.getLoginUser(request);
        Long userId = loginUser == null ? SecurityUtils.getUserId() : loginUser.getUserId();
        String userName = loginUser == null ? SecurityUtils.getUsername() : loginUser.getUsername();
        AttendanceRecord record = attendanceRecordService.signIn(userId, userName);
        return success(record);
    }

    @PostMapping("/makeup-sign")
    public AjaxResult makeupSign(HttpServletRequest request, @RequestBody AttendanceMakeupRequestVo requestVo)
    {
        LoginUser loginUser = tokenService.getLoginUser(request);
        Long userId = loginUser == null ? SecurityUtils.getUserId() : loginUser.getUserId();
        String userName = loginUser == null ? SecurityUtils.getUsername() : loginUser.getUsername();
        AttendanceRecord record = attendanceRecordService.makeupSign(userId, userName, requestVo);
        return success(record);
    }

    @GetMapping("/history")
    public AjaxResult history(HttpServletRequest request,
                              @RequestParam(value = "startDate", required = false) String startDate,
                              @RequestParam(value = "endDate", required = false) String endDate)
    {
        LoginUser loginUser = tokenService.getLoginUser(request);
        Long userId = loginUser == null ? SecurityUtils.getUserId() : loginUser.getUserId();
        return success(attendanceRecordService.listMyHistory(userId, startDate, endDate));
    }
}
