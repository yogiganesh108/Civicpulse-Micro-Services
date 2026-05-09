package com.example.GrievanceService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.example.GrievanceService.dto.GrievanceResponse;
import com.example.GrievanceService.entity.Grievance;
import com.example.GrievanceService.repository.GrievanceRepository;
import com.example.GrievanceService.spec.GrievanceSpecification;
import com.example.GrievanceService.workflow.entity.GrievanceStatus;

import java.time.LocalDateTime;

@Service
public class GrievanceQueryService {

    @Autowired
    private GrievanceRepository grievanceRepo;

    public Page<GrievanceResponse> getGrievances(
            int page,
            int size,
            String status,
            Long categoryId,
            Long mandalId,
            LocalDateTime fromDate,
            LocalDateTime toDate) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

        GrievanceStatus statusEnum = null;
        if (status != null) {
            statusEnum = GrievanceStatus.valueOf(status.toUpperCase());
        }

        Page<Grievance> result = grievanceRepo.findAll(
                GrievanceSpecification.filter(statusEnum, categoryId, mandalId, fromDate, toDate),
                pageable);

        return result.map(this::mapToDTO);
    }

    private GrievanceResponse mapToDTO(Grievance g) {
        GrievanceResponse dto = new GrievanceResponse();
        dto.setId(g.getId());
        dto.setTitle(g.getTitle());
        dto.setStatus(g.getStatus().name());
        dto.setPriority(g.getPriority());
        dto.setMandalId(g.getMandalId());

        var c = g.getCategory();
        var cDto = new com.example.GrievanceService.dto.CategoryResponse();
        cDto.setId(c.getId());
        cDto.setName(c.getName());
        dto.setCategory(cDto);

        return dto;
    }
}