package com.project.PowerRangerPrj.dto.response;

public class JobDetailResponse {
    private Long jobId;
    private String title;
    private String salaryRange;
    private String companyName;

    // Các thông tin minh bạch theo yêu cầu
    private boolean isVerifiedEmployer; // Badge verified
    private String allowanceInfo;       // Phụ cấp (allowance)
    private boolean hasMentor;          // Có mentor hướng dẫn không
    private boolean hasOfficialOpportunity; // Cơ hội lên chính thức

    public JobDetailResponse() {}

    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSalaryRange() { return salaryRange; }
    public void setSalaryRange(String salaryRange) { this.salaryRange = salaryRange; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public boolean isVerifiedEmployer() { return isVerifiedEmployer; }
    public void setVerifiedEmployer(boolean verifiedEmployer) { isVerifiedEmployer = verifiedEmployer; }

    public String getAllowanceInfo() { return allowanceInfo; }
    public void setAllowanceInfo(String allowanceInfo) { this.allowanceInfo = allowanceInfo; }

    public boolean isHasMentor() { return hasMentor; }
    public void setHasMentor(boolean hasMentor) { this.hasMentor = hasMentor; }

    public boolean isHasOfficialOpportunity() { return hasOfficialOpportunity; }
    public void setHasOfficialOpportunity(boolean hasOfficialOpportunity) { this.hasOfficialOpportunity = hasOfficialOpportunity; }
}