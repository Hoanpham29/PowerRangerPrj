package com.project.PowerRangerPrj.dto.request;

public class OnboardingRequest {
    private String skills;
    private String pastExperiences; // Trải nghiệm, hoạt động quá khứ
    private String careerGoals;     // Mục tiêu tìm việc

    public OnboardingRequest() {}

    public OnboardingRequest(String skills, String pastExperiences, String careerGoals) {
        this.skills = skills;
        this.pastExperiences = pastExperiences;
        this.careerGoals = careerGoals;
    }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getPastExperiences() { return pastExperiences; }
    public void setPastExperiences(String pastExperiences) { this.pastExperiences = pastExperiences; }

    public String getCareerGoals() { return careerGoals; }
    public void setCareerGoals(String careerGoals) { this.careerGoals = careerGoals; }
}