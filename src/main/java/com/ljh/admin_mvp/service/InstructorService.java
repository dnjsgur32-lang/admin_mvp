package com.ljh.admin_mvp.service;

import com.ljh.admin_mvp.dto.*;
import com.ljh.admin_mvp.mapper.InstructorMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 강사 관리 서비스
 * - 목록/상세/등록/수정/상태변경
 */
@Service
public class InstructorService {

    private final InstructorMapper instructorMapper;

    public InstructorService(InstructorMapper instructorMapper) {
        this.instructorMapper = instructorMapper;
    }

    // ===== 목록 =====
    public PageResponse<InstructorListRow> getInstructorList(
            Integer page, Integer size,
            Long branchId, Long sportId,
            String statusCd, String keyword
    ) {
        int p = (page == null || page < 1) ? 1 : page;
        int s = (size == null || size < 1) ? 10 : size;
        int offset = (p - 1) * s;

        long total = instructorMapper.countInstructorList(branchId, sportId, statusCd, keyword);
        List<InstructorListRow> items = instructorMapper.findInstructorList(
                branchId, sportId, statusCd, keyword, offset, s
        );

        return new PageResponse<>(p, s, total, items);
    }

    // ===== 상세 =====
    public InstructorDetailResponse getInstructorDetail(Long instructorId) {
        InstructorDetailResponse base = instructorMapper.findInstructorDetailBase(instructorId);
        if (base == null) return null;

        List<InstructorDetailResponse.SportSimple> sports =
                instructorMapper.findInstructorSports(instructorId);
        base.setSports(sports);
        return base;
    }

    // ===== 등록 =====
    @Transactional
    public Long createInstructor(InstructorUpsertRequest req) {
        String status = (req.getStatusCd() == null || req.getStatusCd().isBlank())
                ? "ACTIVE" : req.getStatusCd();

        instructorMapper.insertInstructor(
                req.getName(),
                req.getPhone(),
                req.getEmail(),
                req.getBranchId(),
                status,
                req.getIntro(),
                req.getCareer(),
                req.getCert(),
                req.getJoinDt()
        );

        Long newId = instructorMapper.lastInsertId();

        saveInstructorSports(newId, req.getSportIds(), req.getMainSportId());

        return newId;
    }

    // ===== 수정 =====
    @Transactional
    public boolean updateInstructor(Long instructorId, InstructorUpsertRequest req) {
        int updated = instructorMapper.updateInstructor(
                instructorId,
                req.getName(),
                req.getPhone(),
                req.getEmail(),
                req.getBranchId(),
                req.getIntro(),
                req.getCareer(),
                req.getCert(),
                req.getJoinDt()
        );

        instructorMapper.deleteInstructorSports(instructorId);
        saveInstructorSports(instructorId, req.getSportIds(), req.getMainSportId());

        return updated > 0;
    }

    // ===== 상태 변경 =====
    public boolean changeStatus(Long instructorId, InstructorStatusRequest req) {
        int updated = instructorMapper.updateInstructorStatus(
                instructorId, req.getStatusCd(), req.getRetireDt()
        );
        return updated > 0;
    }

    // ===== 공통: 종목 저장 =====
    private void saveInstructorSports(Long instructorId, List<Long> sportIds, Long mainSportId) {
        if (sportIds == null || sportIds.isEmpty()) return;

        int seq = 1;
        for (Long sportId : sportIds) {
            String mainYn = (mainSportId != null && mainSportId.equals(sportId)) ? "Y" : "N";
            instructorMapper.insertInstructorSport(instructorId, sportId, mainYn, seq++);
        }
    }
}
