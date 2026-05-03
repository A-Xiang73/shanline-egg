package com.ruoyi.delivery.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;
import org.apache.ibatis.type.Alias;

/**
 * 员工请假申请表 sl_leave_request
 */
@Alias("LeaveRequest")
public class LeaveRequest
{
    private Long id;
    private Long userId;
    private String userName;
    private LocalDate leaveDateStart;
    private LocalDate leaveDateEnd;
    private String leaveType;
    private String reason;
    private String status;
    private Integer isDeleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public LocalDate getLeaveDateStart() { return leaveDateStart; }
    public void setLeaveDateStart(LocalDate leaveDateStart) { this.leaveDateStart = leaveDateStart; }
    public LocalDate getLeaveDateEnd() { return leaveDateEnd; }
    public void setLeaveDateEnd(LocalDate leaveDateEnd) { this.leaveDateEnd = leaveDateEnd; }
    public String getLeaveType() { return leaveType; }
    public void setLeaveType(String leaveType) { this.leaveType = leaveType; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getIsDeleted() { return isDeleted; }
    public void setIsDeleted(Integer isDeleted) { this.isDeleted = isDeleted; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
