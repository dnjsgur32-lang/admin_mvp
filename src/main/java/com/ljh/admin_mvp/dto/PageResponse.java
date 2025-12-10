package com.ljh.admin_mvp.dto;

import java.util.List;

/**
 * 공통 페이징 응답 DTO
 * - React 테이블/페이지네이션에서 그대로 쓰기 좋게 표준화
 */
public class PageResponse<T> {
    private int page;
    private int size;
    private long total;
    private List<T> items;

    public PageResponse(int page, int size, long total, List<T> items) {
        this.page = page;
        this.size = size;
        this.total = total;
        this.items = items;
    }

    public int getPage() { return page; }
    public int getSize() { return size; }
    public long getTotal() { return total; }
    public List<T> getItems() { return items; }
}
