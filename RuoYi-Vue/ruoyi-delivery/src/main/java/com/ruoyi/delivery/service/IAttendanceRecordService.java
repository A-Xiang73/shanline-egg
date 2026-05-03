package com.ruoyi.delivery.service;

import java.util.List;
import com.ruoyi.delivery.domain.AttendanceRecord;
import com.ruoyi.delivery.domain.vo.AttendanceHistoryVo;
import com.ruoyi.delivery.domain.vo.AttendanceMakeupRequestVo;
import com.ruoyi.delivery.domain.vo.AttendanceTodayVo;

public interface IAttendanceRecordService
{
    AttendanceTodayVo getTodayStatus(Long userId);

    AttendanceRecord signIn(Long userId, String userName);

    AttendanceRecord makeupSign(Long userId, String userName, AttendanceMakeupRequestVo requestVo);

    List<AttendanceHistoryVo> listMyHistory(Long userId, String startDate, String endDate);
}
