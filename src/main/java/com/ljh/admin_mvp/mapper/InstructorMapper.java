package com.ljh.admin_mvp.mapper;

import com.ljh.admin_mvp.dto.InstructorListQuery;
import com.ljh.admin_mvp.dto.InstructorListRow;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface InstructorMapper {

    List<InstructorListRow> selectInstructorList(InstructorListQuery query);

    long countInstructorList(InstructorListQuery query);

    // 기존 상세/등록/상태변경 메서드가 있다면
    // 이 파일에 그대로 추가 유지해도 됨
}
