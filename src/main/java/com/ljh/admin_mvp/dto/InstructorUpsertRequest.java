package com.ljh.admin_mvp.dto;

import java.util.List;

/**
 * 강사 등록/수정 요청 DTO
 * - 와이어프레임 입력 필드에 맞춘 최소 구조
 */
public class InstructorUpsertRequest {

    private String name;          // instructor_nm
    private String phone;         // phone_no
    private String email;         // email_addr
    private Long branchId;        // branch_id

    private String statusCd;      // instructor_status_cd (등록은 기본 ACTIVE 추천)
    private String intro;         // intro_txt
    private String career;        // career_txt
    private String cert;          // cert_txt

    private String joinDt;        // "YYYY-MM-DD"
    private String retireDt;      // "YYYY-MM-DD" (퇴사 시)

    private List<Long> sportIds;  // 담당 종목 목록
    private Long mainSportId;     // 주 종목

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Long getBranchId() { return branchId; }
    public void setBranchId(Long branchId) { this.branchId = branchId; }

    public String getStatusCd() { return statusCd; }
    public void setStatusCd(String statusCd) { this.statusCd = statusCd; }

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

    public List<Long> getSportIds() { return sportIds; }
    public void setSportIds(List<Long> sportIds) { this.sportIds = sportIds; }

    public Long getMainSportId() { return mainSportId; }
    public void setMainSportId(Long mainSportId) { this.mainSportId = mainSportId; }
}
