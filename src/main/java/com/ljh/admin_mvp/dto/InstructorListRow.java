package com.ljh.admin_mvp.dto;

public class InstructorListRow {
    private Long instructorId;
    private String name;

    private Long branchId;
    private String branchName;

    private String sports;     // "헬스, 수영" 형태로 합쳐서 반환
    private String statusCd;   // ACTIVE/LEAVE/RETIRED
    private String statusName; // 재직/휴직/퇴사(후에 코드 테이블 붙이면 확장)

    private String phone;

    public Long getInstructorId() { return instructorId; }
    public void setInstructorId(Long instructorId) { this.instructorId = instructorId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Long getBranchId() { return branchId; }
    public void setBranchId(Long branchId) { this.branchId = branchId; }

    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }

    public String getSports() { return sports; }
    public void setSports(String sports) { this.sports = sports; }

    public String getStatusCd() { return statusCd; }
    public void setStatusCd(String statusCd) { this.statusCd = statusCd; }

    public String getStatusName() { return statusName; }
    public void setStatusName(String statusName) { this.statusName = statusName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}