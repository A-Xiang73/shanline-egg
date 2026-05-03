package com.ruoyi.delivery.service;

import java.util.List;
import com.ruoyi.delivery.domain.LeaveRequest;
import com.ruoyi.delivery.domain.vo.LeaveRequestVo;

public interface ILeaveRequestService
{
    LeaveRequest submitLeave(Long userId, String userName, LeaveRequestVo requestVo);

    List<LeaveRequest> listMyLeaves(Long userId, String startDate, String endDate);
}
