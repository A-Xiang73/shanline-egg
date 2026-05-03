package com.ruoyi.delivery.service.impl;

import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.delivery.domain.LeaveRequest;
import com.ruoyi.delivery.domain.vo.LeaveRequestVo;
import com.ruoyi.delivery.mapper.LeaveRequestMapper;
import com.ruoyi.delivery.service.ILeaveRequestService;

@Service
public class LeaveRequestServiceImpl implements ILeaveRequestService
{
    @Autowired
    private LeaveRequestMapper leaveRequestMapper;

    @Override
    public LeaveRequest submitLeave(Long userId, String userName, LeaveRequestVo requestVo)
    {
        if (requestVo == null)
        {
            throw new ServiceException("请假信息不能为空");
        }
        if (requestVo.getLeaveDateStart() == null || requestVo.getLeaveDateStart().trim().isEmpty())
        {
            throw new ServiceException("请先选择请假开始日期");
        }
        if (requestVo.getLeaveDateEnd() == null || requestVo.getLeaveDateEnd().trim().isEmpty())
        {
            throw new ServiceException("请先选择请假结束日期");
        }
        if (requestVo.getReason() == null || requestVo.getReason().trim().isEmpty())
        {
            throw new ServiceException("请填写请假原因");
        }

        LocalDate startDate;
        LocalDate endDate;
        try
        {
            startDate = LocalDate.parse(requestVo.getLeaveDateStart());
            endDate = LocalDate.parse(requestVo.getLeaveDateEnd());
        }
        catch (Exception ex)
        {
            throw new ServiceException("请假日期格式不正确");
        }

        if (endDate.isBefore(startDate))
        {
            throw new ServiceException("请假结束日期不能早于开始日期");
        }

        List<LeaveRequest> overlappingLeaves = leaveRequestMapper.selectOverlappingLeaves(userId, startDate, endDate);
        if (!overlappingLeaves.isEmpty())
        {
            LeaveRequest overlap = overlappingLeaves.get(0);
            throw new ServiceException(overlap.getLeaveDateStart() + "已请假，请重新选择正确天数");
        }

        LeaveRequest request = new LeaveRequest();
        request.setUserId(userId);
        request.setUserName(userName);
        request.setLeaveDateStart(startDate);
        request.setLeaveDateEnd(endDate);
        request.setLeaveType(requestVo.getLeaveType() == null ? "personal" : requestVo.getLeaveType());
        request.setReason(requestVo.getReason().trim());
        request.setStatus("pending");
        request.setIsDeleted(0);
        leaveRequestMapper.insertLeaveRequest(request);
        return request;
    }

    @Override
    public List<LeaveRequest> listMyLeaves(Long userId, String startDate, String endDate)
    {
        LocalDate start = null;
        LocalDate end = null;
        try
        {
            if (startDate != null && !startDate.trim().isEmpty())
            {
                start = LocalDate.parse(startDate.trim());
            }
            if (endDate != null && !endDate.trim().isEmpty())
            {
                end = LocalDate.parse(endDate.trim());
            }
        }
        catch (Exception ex)
        {
            throw new ServiceException("请假日期查询参数格式不正确");
        }
        return leaveRequestMapper.selectLeaveRequestList(userId, start, end);
    }
}
