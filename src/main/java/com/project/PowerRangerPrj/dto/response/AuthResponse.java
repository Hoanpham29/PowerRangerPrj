package com.project.PowerRangerPrj.dto.response;

public class AuthResponse {
    private String token;
    private Long candidateId;
    private String candidateType;

    public AuthResponse() {}

    public AuthResponse(String token, Long candidateId, String candidateType) {
        this.token = token;
        this.candidateId = candidateId;
        this.candidateType = candidateType;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public Long getCandidateId() { return candidateId; }
    public void setCandidateId(Long candidateId) { this.candidateId = candidateId; }

    public String getCandidateType() { return candidateType; }
    public void setCandidateType(String candidateType) { this.candidateType = candidateType; }
}