package com.example.GrievanceService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import com.example.GrievanceService.common.ApiResponse;
import com.example.GrievanceService.dto.GrievanceResponse;
import com.example.GrievanceService.service.GrievanceQueryService;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceQueryController {

    @Autowired
    private GrievanceQueryService service;

    @GetMapping
    public ApiResponse<Page<GrievanceResponse>> getGrievances(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long mandalId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toDate) {
        var result =service.getGrievances(page, size, status, categoryId, mandalId, fromDate, toDate);
        return new ApiResponse(true, "Grievances retrieved successfully", result);
    }
}