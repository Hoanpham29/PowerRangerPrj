package com.project.PowerRangerPrj.dto.response;

public class JobMatchResponse {
    private JobDetailResponse jobDetail; // Gợi ý job đáng chuyển
    private int matchScore;              // Điểm phù hợp (Ví dụ: 85%)
    private String fitExplanation;       // Tại sao phù hợp
    private String improvementSuggestions; // Cải thiện profile điều gì để tăng độ phù hợp

    public JobMatchResponse() {}

    public JobDetailResponse getJobDetail() { return jobDetail; }
    public void setJobDetail(JobDetailResponse jobDetail) { this.jobDetail = jobDetail; }

    public int getMatchScore() { return matchScore; }
    public void setMatchScore(int matchScore) { this.matchScore = matchScore; }

    public String getFitExplanation() { return fitExplanation; }
    public void setFitExplanation(String fitExplanation) { this.fitExplanation = fitExplanation; }

    public String getImprovementSuggestions() { return improvementSuggestions; }
    public void setImprovementSuggestions(String improvementSuggestions) { this.improvementSuggestions = improvementSuggestions; }
}