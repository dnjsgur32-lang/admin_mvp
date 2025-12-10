package com.ljh.admin_mvp.service;

import com.ljh.admin_mvp.dto.InstructorListQuery;
import com.ljh.admin_mvp.dto.InstructorListResponse;
import com.ljh.admin_mvp.dto.InstructorListRow;
import com.ljh.admin_mvp.mapper.InstructorMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorMapper instructorMapper;

    public InstructorService(InstructorMapper instructorMapper) {
        this.instructorMapper = instructorMapper;
    }

    /**
     * 강사 목록 조회
     * - 필터 + 검색 + 페이징
     */
    public InstructorListResponse getInstructorList(InstructorListQuery query) {
        List<InstructorListRow> items = instructorMapper.selectInstructorList(query);
        long total = instructorMapper.countInstructorList(query);

        return new InstructorListResponse(items, query.getPage(), query.getSize(), total);
    }
}
