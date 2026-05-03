package com.ruoyi.delivery.mapper;

import java.time.LocalDate;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.delivery.domain.AttendanceRecord;
import com.ruoyi.delivery.domain.vo.AttendanceHistoryVo;

public interface AttendanceRecordMapper
{
    AttendanceRecord selectTodayRecord(@Param("userId") Long userId, @Param("attendanceDate") LocalDate attendanceDate);

    int insertAttendanceRecord(AttendanceRecord record);

    List<AttendanceHistoryVo> selectHistoryList(@Param("userId") Long userId,
                                                @Param("startDate") LocalDate startDate,
                                                @Param("endDate") LocalDate endDate);
}
