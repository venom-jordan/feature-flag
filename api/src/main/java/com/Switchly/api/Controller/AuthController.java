package com.Switchly.api.Controller;


import com.Switchly.api.Service.AuthService;
import com.Switchly.api.dto.SignupRequest;
import com.Switchly.api.dto.SignupResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController( AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/signup")
    @ResponseStatus(HttpStatus.CREATED)
    public SignupResponse signup(@Valid @RequestBody SignupRequest request){
        return authService.signup(request);
    }
}
