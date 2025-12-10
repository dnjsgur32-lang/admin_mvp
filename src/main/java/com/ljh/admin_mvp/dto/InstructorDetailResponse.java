package com.ljh.admin_mvp.dto;

import java.util.List;

/**
 * 강사 상세 응답 DTO
 * - 상세 화면에 필요한 데이터만 묶어서 반환
 */
public class InstructorDetailResponse {

    private Long instructorId;
    private String name;
    private String phone;
    private String email;

    private Long branchId;
    private String branchName;

    private String statusCd;
    private String statusName;

    private String intro;
    private String career;
    private String cert;

    private String joinDt;
    private String retireDt;

    private List<SportSimple> sports;

    public static class SportSimple {
        private Long sportId;
        private String sportName;
        private String mainYn;

        public Long getSportId() { return sportId; }
        public void setSportId(Long sportId) { this.sportId = sportId; }

        public String getSportName() { return sportName; }
        public void setSportName(String sportName) { this.sportName = sportName; }

        public String getMainYn() { return mainYn; }
        public void setMainYn(String mainYn) { this.mainYn = mainYn; }
    }

    public Long getInstructorId() { return instructorId; }
    public void setInstructorId(Long instructorId) { this.instructorId = instructorId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Long getBranchId() { return branchId; }
    public void setBranchId(Long branchId) { this.branchId = branchId; }

    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }

    public String getStatusCd() { return statusCd; }
    public void setStatusCd(String statusCd) { this.statusCd = statusCd; }

    public String getStatusName() { return statusName; }
    public void setStatusName(String statusName) { this.statusName = statusName; }

    public String getIntro() { return intro; }
    public void setIntro(String intro) { this.intro = intro; }

    public String getCareer() { return career; }
    public void setCareer(String career) { this.career = career; }

    public String getCert() { return cert; }
    public void setCert(String cert) { this.cert = cert; }

    public String getJoinDt() { return joinDt; }
    public void setJoinDt(String joinDt) { this.joinDt = joinDt; }

    public String getRetireDt() { return retireDt; }
    public void setRetireDt(String retireDt) { this.retireDt = retireDt; }

    public List<SportSimple> getSports() { return sports; }
    public void setSports(List<SportSimple> sports) { this.sports = sports; }
}
