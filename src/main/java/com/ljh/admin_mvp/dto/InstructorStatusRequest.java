package com.ljh.admin_mvp.dto;

/**
 * 강사 상태 변경 요청
 * - 퇴사 처리 포함
 */
public class InstructorStatusRequest {
    private String statusCd; // ACTIVE/LEAVE/RETIRED
    private String retireDt; // 퇴사일(선택)

    public String getStatusCd() { return statusCd; }
    public void setStatusCd(String statusCd) { this.statusCd = statusCd; }

    public String getRetireDt() { return retireDt; }
    public void setRetireDt(String retireDt) { this.retireDt = retireDt; }
}
