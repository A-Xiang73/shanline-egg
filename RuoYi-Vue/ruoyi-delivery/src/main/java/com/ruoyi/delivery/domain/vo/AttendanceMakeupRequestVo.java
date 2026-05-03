package com.ruoyi.delivery.domain.vo;

/**
 * 补签请求对象
 */
public class AttendanceMakeupRequestVo
{
    private String attendanceDate;
    private String remark;

    public String getAttendanceDate() { return attendanceDate; }
    public void setAttendanceDate(String attendanceDate) { this.attendanceDate = attendanceDate; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}
