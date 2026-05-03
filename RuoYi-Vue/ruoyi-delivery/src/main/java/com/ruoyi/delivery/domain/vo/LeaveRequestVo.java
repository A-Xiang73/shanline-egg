package com.ruoyi.delivery.domain.vo;

public class LeaveRequestVo
{
    private String leaveDateStart;
    private String leaveDateEnd;
    private String leaveType;
    private String reason;

    public String getLeaveDateStart() { return leaveDateStart; }
    public void setLeaveDateStart(String leaveDateStart) { this.leaveDateStart = leaveDateStart; }
    public String getLeaveDateEnd() { return leaveDateEnd; }
    public void setLeaveDateEnd(String leaveDateEnd) { this.leaveDateEnd = leaveDateEnd; }
    public String getLeaveType() { return leaveType; }
    public void setLeaveType(String leaveType) { this.leaveType = leaveType; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
