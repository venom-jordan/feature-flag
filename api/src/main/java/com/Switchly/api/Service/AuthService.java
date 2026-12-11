package com.Switchly.api.Service;


import com.Switchly.api.Exception.ConflictException;
import com.Switchly.api.Model.*;
import com.Switchly.api.Repository.MembershipRepository;
import com.Switchly.api.Repository.UserRepository;
import com.Switchly.api.dto.SignupRequest;
import com.Switchly.api.dto.SignupResponse;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final MembershipRepository membershipRepository;
    private final OrganizationService organizationService;
    private final ProjectService projectService;

    private  final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(UserRepository userRepository , MembershipRepository membershipRepository , OrganizationService organizationService,ProjectService projectService){
        this.userRepository = userRepository;
        this.membershipRepository = membershipRepository;
        this.organizationService = organizationService;
        this.projectService = projectService;
    }

    @Transactional
    public SignupResponse signup(SignupRequest request){
        String email = request.email().trim().toLowerCase();

        if(userRepository.existsByEmail(email)){
            throw new ConflictException("An account with email " + email + " already exists");
        }


        String passwordHash = passwordEncoder.encode(request.password());
        User user = userRepository.save(new User(UUID.randomUUID(),email,passwordHash, request.name()));

        Organization organization = organizationService.create(request.organizationName());

        membershipRepository.save(new Membership(UUID.randomUUID(),user.getId(),organization.getId(), Role.TENANT_ADMIN));
        if(request.organizationName().equals("crash test")){
            throw new IllegalStateException("simulated a crash for testing ");
        }
        Project project = projectService.create(organization.getId(),"Default project");

        return  new SignupResponse(user.getId(),user.getEmail(),user.getName(),organization.getId(),organization.getName(),project.getId());

    }
}
