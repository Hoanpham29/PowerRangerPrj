package com.project.PowerRangerPrj.dto.request;

public class JobSearchRequest {
    private String keyword;
    private Double minSalary;
    private String location; // Khoảng cách hoặc khu vực

    public JobSearchRequest() {}

    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }

    public Double getMinSalary() { return minSalary; }
    public void setMinSalary(Double minSalary) { this.minSalary = minSalary; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}