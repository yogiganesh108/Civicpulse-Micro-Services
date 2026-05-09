package com.example.GrievanceService.workflow.dto;

import jakarta.validation.constraints.NotBlank;

public class StatusRequest {

    @NotBlank(message = "Status is required")
    private String status;

    @NotBlank(message = "Remarks are required")
    private String remarks;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}