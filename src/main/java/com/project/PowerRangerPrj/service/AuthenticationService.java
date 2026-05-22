package com.project.PowerRangerPrj.service;


import com.project.PowerRangerPrj.dto.request.AuthenticationRequest;
import com.project.PowerRangerPrj.dto.request.RegisterRequest;
import com.project.PowerRangerPrj.dto.response.AuthenticationResponse;

public interface AuthenticationService {
    void register(RegisterRequest input) throws Exception;

    AuthenticationResponse login(AuthenticationRequest request);
}
