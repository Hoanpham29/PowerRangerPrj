package com.project.PowerRangerPrj.dto.request;

public class ApplicationSubmitRequest {
    private Long jobId;
    private String cvUrl;

    public ApplicationSubmitRequest() {}

    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }

    public String getCvUrl() { return cvUrl; }
    public void setCvUrl(String cvUrl) { this.cvUrl = cvUrl; }
}