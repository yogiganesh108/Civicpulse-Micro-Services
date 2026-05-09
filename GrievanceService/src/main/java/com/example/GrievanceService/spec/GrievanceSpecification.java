package com.example.GrievanceService.spec;

import org.springframework.data.jpa.domain.Specification;
import com.example.GrievanceService.entity.Grievance;
import com.example.GrievanceService.workflow.entity.GrievanceStatus;

import java.time.LocalDateTime;

public class GrievanceSpecification {

    public static Specification<Grievance> filter(
            GrievanceStatus status,
            Long categoryId,
            Long mandalId,
            LocalDateTime fromDate,
            LocalDateTime toDate) {
        return (root, query, cb) -> {

            var predicate = cb.conjunction();

            if (status != null) {
                predicate = cb.and(predicate,
                        cb.equal(root.get("status"), status));
            }

            if (categoryId != null) {
                predicate = cb.and(predicate,
                        cb.equal(root.get("category").get("id"), categoryId));
            }

            if (mandalId != null) {
                predicate = cb.and(predicate,
                        cb.equal(root.get("mandalId"), mandalId));
            }

            if (fromDate != null) {
                predicate = cb.and(predicate,
                        cb.greaterThanOrEqualTo(root.get("createdAt"), fromDate));
            }

            if (toDate != null) {
                predicate = cb.and(predicate,
                        cb.lessThanOrEqualTo(root.get("createdAt"), toDate));
            }

            return predicate;
        };
    }
}