package com.ruoyi.delivery.domain.vo;

/**
 * 今日签到状态返回对象
 */
public class AttendanceTodayVo
{
    private Boolean signed;
    private String attendanceDate;
    private String signInTime;

    public Boolean getSigned() { return signed; }
    public void setSigned(Boolean signed) { this.signed = signed; }
    public String getAttendanceDate() { return attendanceDate; }
    public void setAttendanceDate(String attendanceDate) { this.attendanceDate = attendanceDate; }
    public String getSignInTime() { return signInTime; }
    public void setSignInTime(String signInTime) { this.signInTime = signInTime; }
}
