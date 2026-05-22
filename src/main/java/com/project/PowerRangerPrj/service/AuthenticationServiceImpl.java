package com.project.PowerRangerPrj.service;

import com.project.PowerRangerPrj.dto.request.AuthenticationRequest;
import com.project.PowerRangerPrj.dto.request.RegisterRequest;
import com.project.PowerRangerPrj.dto.response.AuthenticationResponse;
import com.project.PowerRangerPrj.entity.Authority;
import com.project.PowerRangerPrj.entity.Candidate;
import com.project.PowerRangerPrj.repository.CandidateRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class AuthenticationServiceImpl implements AuthenticationService{

    private final CandidateRepository candidateRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthenticationServiceImpl(CandidateRepository candidateRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.candidateRepository = candidateRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Override
    @Transactional
    public void register(RegisterRequest input) throws Exception {

        if(isEmailTaken(input.getEmail())){
            throw  new Exception("Email already taken");
        }

        Candidate candidate = buildNewCandidate(input);
        candidateRepository.save(candidate);
    }

    //Login
    @Override
    @Transactional(readOnly = true)
    public AuthenticationResponse login(AuthenticationRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        Candidate candidate = candidateRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        String jwtToken = jwtService.generateToken(new HashMap<>(), candidate);

        return new AuthenticationResponse(jwtToken);
    }

    private boolean isEmailTaken(String email){
        return candidateRepository.findByEmail(email).isPresent();
    }

    private Candidate buildNewCandidate(RegisterRequest input){
        Candidate candidate = new Candidate();
        candidate.setFullName(input.getFullName());
        candidate.setEmail(input.getEmail());
        candidate.setPassword(passwordEncoder.encode(input.getPassword()));
        candidate.setAuthorities(initialAuthority());
        return candidate;
    }

    private List<Authority> initialAuthority(){
        boolean isFirstUser = candidateRepository.count() == 0;
        List<Authority> authorities = new ArrayList<>();
        authorities.add(new Authority("ROLE_EMPLOYEE"));

        if(isFirstUser){
            authorities.add(new Authority("ROLE_ADMIN"));
        }

        return authorities;
    }
}
