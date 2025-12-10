package com.ljh.admin_mvp.dto;

/**
 * 강사 목록 검색 조건 + 페이징 파라미터
 */
public class InstructorListQuery {

    private Long branchId;     // 지점 필터
    private Long sportId;      // 종목 필터(보유 종목 기준)
    private String statusCd;   // 상태 필터 (ACTIVE/LEAVE/RETIRED)
    private String keyword;    // 강사명/연락처 검색

    private int page = 1;      // 1-base
    private int size = 10;

    public Long getBranchId() { return branchId; }
    public void setBranchId(Long branchId) { this.branchId = branchId; }

    public Long getSportId() { return sportId; }
    public void setSportId(Long sportId) { this.sportId = sportId; }

    public String getStatusCd() { return statusCd; }
    public void setStatusCd(String statusCd) { this.statusCd = statusCd; }

    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }

    public int getPage() { return page; }
    public void setPage(int page) { this.page = page; }

    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }

    /**
     * MyBatis LIMIT/OFFSET용 offset 계산
     */
    public int getOffset() {
        int safePage = Math.max(page, 1);
        int safeSize = Math.max(size, 1);
        return (safePage - 1) * safeSize;
    }
}
