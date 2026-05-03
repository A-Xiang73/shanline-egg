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
import com.ruoyi.delivery.domain.LeaveRequest;
import com.ruoyi.delivery.domain.vo.LeaveRequestVo;
import com.ruoyi.delivery.service.ILeaveRequestService;
import com.ruoyi.framework.web.service.TokenService;

@RestController
@RequestMapping("/attendance")
public class LeaveRequestController extends BaseController
{
    @Autowired
    private ILeaveRequestService leaveRequestService;

    @Autowired
    private TokenService tokenService;

    @PostMapping("/leave")
    public AjaxResult submitLeave(HttpServletRequest request, @RequestBody LeaveRequestVo requestVo)
    {
        LoginUser loginUser = tokenService.getLoginUser(request);
        Long userId = loginUser == null ? SecurityUtils.getUserId() : loginUser.getUserId();
        String userName = loginUser == null ? SecurityUtils.getUsername() : loginUser.getUsername();
        LeaveRequest result = leaveRequestService.submitLeave(userId, userName, requestVo);
        return success(result);
    }

    @GetMapping("/leaves")
    public AjaxResult listLeaves(HttpServletRequest request,
                                 @RequestParam(value = "startDate", required = false) String startDate,
                                 @RequestParam(value = "endDate", required = false) String endDate)
    {
        LoginUser loginUser = tokenService.getLoginUser(request);
        Long userId = loginUser == null ? SecurityUtils.getUserId() : loginUser.getUserId();
        return success(leaveRequestService.listMyLeaves(userId, startDate, endDate));
    }
}
