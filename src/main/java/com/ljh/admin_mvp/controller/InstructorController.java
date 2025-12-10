package com.ljh.admin_mvp.controller;

import com.ljh.admin_mvp.dto.InstructorListQuery;
import com.ljh.admin_mvp.dto.InstructorListResponse;
import com.ljh.admin_mvp.service.InstructorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    /**
     * 강사 목록 API
     * 예)
     * /api/instructors?page=1&size=10
     * /api/instructors?branchId=1
     * /api/instructors?sportId=2
     * /api/instructors?statusCd=ACTIVE
     * /api/instructors?keyword=홍
     */
    @GetMapping
    public InstructorListResponse list(InstructorListQuery query) {
        return instructorService.getInstructorList(query);
    }
}
