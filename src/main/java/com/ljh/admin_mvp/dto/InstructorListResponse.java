package com.ljh.admin_mvp.dto;

import java.util.List;

/**
 * 강사 목록 응답 래퍼
 */
public class InstructorListResponse {

    private List<InstructorListRow> items;

    private int page;
    private int size;

    private long total;
    private int totalPages;

    public InstructorListResponse() {}

    public InstructorListResponse(List<InstructorListRow> items, int page, int size, long total) {
        this.items = items;
        this.page = page;
        this.size = size;
        this.total = total;

        int safeSize = Math.max(size, 1);
        this.totalPages = (int) Math.ceil((double) total / safeSize);
    }

    public List<InstructorListRow> getItems() { return items; }
    public void setItems(List<InstructorListRow> items) { this.items = items; }

    public int getPage() { return page; }
    public void setPage(int page) { this.page = page; }

    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }

    public long getTotal() { return total; }
    public void setTotal(long total) { this.total = total; }

    public int getTotalPages() { return totalPages; }
    public void setTotalPages(int totalPages) { this.totalPages = totalPages; }
}
