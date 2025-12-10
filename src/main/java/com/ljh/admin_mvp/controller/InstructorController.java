package com.ljh.admin_mvp.controller;

import com.ljh.admin_mvp.dto.*;
import com.ljh.admin_mvp.service.InstructorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 강사 관리 API
 */
@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    // 1) 목록
    @GetMapping
    public PageResponse<InstructorListRow> list(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) Long branchId,
            @RequestParam(required = false) Long sportId,
            @RequestParam(required = false) String statusCd,
            @RequestParam(required = false) String keyword
    ) {
        return instructorService.getInstructorList(page, size, branchId, sportId, statusCd, keyword);
    }

    // 2) 상세
    @GetMapping("/{id}")
    public ResponseEntity<InstructorDetailResponse> detail(@PathVariable("id") Long id) {
        InstructorDetailResponse res = instructorService.getInstructorDetail(id);
        if (res == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(res);
    }

    // 3) 등록
    @PostMapping
    public ResponseEntity<?> create(@RequestBody InstructorUpsertRequest req) {
        Long newId = instructorService.createInstructor(req);
        return ResponseEntity.ok(newId);
    }

    // 4) 수정
    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable("id") Long id,
            @RequestBody InstructorUpsertRequest req
    ) {
        boolean ok = instructorService.updateInstructor(id, req);
        if (!ok) return ResponseEntity.notFound().build();
        return ResponseEntity.ok("OK");
    }

    // 5) 상태 변경(퇴사 포함)
    @PatchMapping("/{id}/status")
    public ResponseEntity<?> changeStatus(
            @PathVariable("id") Long id,
            @RequestBody InstructorStatusRequest req
    ) {
        boolean ok = instructorService.changeStatus(id, req);
        if (!ok) return ResponseEntity.notFound().build();
        return ResponseEntity.ok("OK");
    }
}
