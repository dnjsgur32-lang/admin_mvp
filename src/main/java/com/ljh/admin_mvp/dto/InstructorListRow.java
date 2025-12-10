package com.ljh.admin_mvp.dto;

/**
 * 강사 목록 1행 응답 DTO
 * - 목록에 필요한 최소 정보만 포함
 */
public class InstructorListRow {

    private Long instructorId;

    private String name;
    private String phone;

    private Long branchId;
    private String branchName;

    private String statusCd;
    private String statusName;

    private String mainSportName; // 대표 종목 1개 요약

    public Long getInstructorId() { return instructorId; }
    public void setInstructorId(Long instructorId) { this.instructorId = instructorId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Long getBranchId() { return branchId; }
    public void setBranchId(Long branchId) { this.branchId = branchId; }

    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }

    public String getStatusCd() { return statusCd; }
    public void setStatusCd(String statusCd) { this.statusCd = statusCd; }

    public String getStatusName() { return statusName; }
    public void setStatusName(String statusName) { this.statusName = statusName; }

    public String getMainSportName() { return mainSportName; }
    public void setMainSportName(String mainSportName) { this.mainSportName = mainSportName; }
}
