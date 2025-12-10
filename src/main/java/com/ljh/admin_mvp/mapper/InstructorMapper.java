package com.ljh.admin_mvp.mapper;

import com.ljh.admin_mvp.dto.InstructorDetailResponse;
import com.ljh.admin_mvp.dto.InstructorListRow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface InstructorMapper {

    // 목록
    List<InstructorListRow> findInstructorList(
            @Param("branchId") Long branchId,
            @Param("sportId") Long sportId,
            @Param("statusCd") String statusCd,
            @Param("keyword") String keyword,
            @Param("offset") int offset,
            @Param("limit") int limit
    );
    long countInstructorList(
            @Param("branchId") Long branchId,
            @Param("sportId") Long sportId,
            @Param("statusCd") String statusCd,
            @Param("keyword") String keyword
    );

    // 상세 기본정보
    InstructorDetailResponse findInstructorDetailBase(@Param("instructorId") Long instructorId);

    // 상세 종목 목록
    List<InstructorDetailResponse.SportSimple> findInstructorSports(@Param("instructorId") Long instructorId);

    // 등록
    int insertInstructor(
            @Param("name") String name,
            @Param("phone") String phone,
            @Param("email") String email,
            @Param("branchId") Long branchId,
            @Param("statusCd") String statusCd,
            @Param("intro") String intro,
            @Param("career") String career,
            @Param("cert") String cert,
            @Param("joinDt") String joinDt
    );

    Long lastInsertId();

    // 강사-종목 초기화/추가
    int deleteInstructorSports(@Param("instructorId") Long instructorId);
    int insertInstructorSport(
            @Param("instructorId") Long instructorId,
            @Param("sportId") Long sportId,
            @Param("mainYn") String mainYn,
            @Param("sortSeq") int sortSeq
    );

    // 수정
    int updateInstructor(
            @Param("instructorId") Long instructorId,
            @Param("name") String name,
            @Param("phone") String phone,
            @Param("email") String email,
            @Param("branchId") Long branchId,
            @Param("intro") String intro,
            @Param("career") String career,
            @Param("cert") String cert,
            @Param("joinDt") String joinDt
    );

    // 상태 변경
    int updateInstructorStatus(
            @Param("instructorId") Long instructorId,
            @Param("statusCd") String statusCd,
            @Param("retireDt") String retireDt
    );
}
