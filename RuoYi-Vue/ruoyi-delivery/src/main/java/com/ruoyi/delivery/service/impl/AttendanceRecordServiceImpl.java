package com.ruoyi.delivery.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.delivery.domain.AttendanceRecord;
import com.ruoyi.delivery.domain.vo.AttendanceHistoryVo;
import com.ruoyi.delivery.domain.vo.AttendanceMakeupRequestVo;
import com.ruoyi.delivery.domain.vo.AttendanceTodayVo;
import com.ruoyi.delivery.mapper.AttendanceRecordMapper;
import com.ruoyi.delivery.service.IAttendanceRecordService;

@Service
public class AttendanceRecordServiceImpl implements IAttendanceRecordService
{
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Autowired
    private AttendanceRecordMapper attendanceRecordMapper;

    @Override
    public AttendanceTodayVo getTodayStatus(Long userId)
    {
        LocalDate today = LocalDate.now();
        AttendanceRecord record = attendanceRecordMapper.selectTodayRecord(userId, today);
        AttendanceTodayVo vo = new AttendanceTodayVo();
        vo.setAttendanceDate(today.toString());
        if (record != null)
        {
            vo.setSigned(true);
            vo.setSignInTime(record.getSignInTime() == null ? null : record.getSignInTime().toString().replace('T', ' '));
        }
        else
        {
            vo.setSigned(false);
        }
        return vo;
    }

    @Override
    public AttendanceRecord signIn(Long userId, String userName)
    {
        LocalDate today = LocalDate.now();
        AttendanceRecord exists = attendanceRecordMapper.selectTodayRecord(userId, today);
        if (exists != null)
        {
            throw new ServiceException("今天已经签到过了");
        }

        AttendanceRecord record = new AttendanceRecord();
        record.setUserId(userId);
        record.setUserName(userName);
        record.setAttendanceDate(today);
        record.setSignInTime(LocalDateTime.now());
        record.setSignInType("normal");
        record.setStatus("signed");
        record.setIsDeleted(0);
        attendanceRecordMapper.insertAttendanceRecord(record);
        return record;
    }

    @Override
    public AttendanceRecord makeupSign(Long userId, String userName, AttendanceMakeupRequestVo requestVo)
    {
        if (requestVo == null || requestVo.getAttendanceDate() == null || requestVo.getAttendanceDate().trim().isEmpty())
        {
            throw new ServiceException("请先选择补签日期");
        }
        LocalDate makeupDate;
        try
        {
            makeupDate = LocalDate.parse(requestVo.getAttendanceDate(), DATE_FORMATTER);
        }
        catch (Exception ex)
        {
            throw new ServiceException("补签日期格式不正确");
        }

        if (makeupDate.isAfter(LocalDate.now()))
        {
            throw new ServiceException("不能补签未来日期");
        }

        AttendanceRecord exists = attendanceRecordMapper.selectTodayRecord(userId, makeupDate);
        if (exists != null)
        {
            throw new ServiceException("该日期已经存在签到记录");
        }

        AttendanceRecord record = new AttendanceRecord();
        record.setUserId(userId);
        record.setUserName(userName);
        record.setAttendanceDate(makeupDate);
        record.setSignInTime(LocalDateTime.now());
        record.setSignInType("makeup");
        record.setStatus("signed");
        record.setRemark(requestVo.getRemark());
        record.setIsDeleted(0);
        attendanceRecordMapper.insertAttendanceRecord(record);
        return record;
    }

    @Override
    public List<AttendanceHistoryVo> listMyHistory(Long userId, String startDate, String endDate)
    {
        LocalDate start = null;
        LocalDate end = null;
        try
        {
            if (startDate != null && !startDate.trim().isEmpty())
            {
                start = LocalDate.parse(startDate.trim(), DATE_FORMATTER);
            }
            if (endDate != null && !endDate.trim().isEmpty())
            {
                end = LocalDate.parse(endDate.trim(), DATE_FORMATTER);
            }
        }
        catch (Exception ex)
        {
            throw new ServiceException("历史查询日期格式不正确");
        }
        return attendanceRecordMapper.selectHistoryList(userId, start, end);
    }
}
