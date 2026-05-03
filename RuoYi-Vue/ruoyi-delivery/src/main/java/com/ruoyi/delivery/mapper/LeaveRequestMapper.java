package com.ruoyi.delivery.mapper;

import java.time.LocalDate;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.delivery.domain.LeaveRequest;

public interface LeaveRequestMapper
{
    int insertLeaveRequest(LeaveRequest request);

    List<LeaveRequest> selectLeaveRequestList(@Param("userId") Long userId,
                                              @Param("leaveDateStart") LocalDate leaveDateStart,
                                              @Param("leaveDateEnd") LocalDate leaveDateEnd);

    List<LeaveRequest> selectOverlappingLeaves(@Param("userId") Long userId,
                                              @Param("leaveDateStart") LocalDate leaveDateStart,
                                              @Param("leaveDateEnd") LocalDate leaveDateEnd);
}
