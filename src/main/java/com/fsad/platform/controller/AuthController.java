package com.fsad.platform.controller;

import com.fsad.platform.dto.AuthDtos;
import com.fsad.platform.service.PlatformService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final PlatformService platformService;

    public AuthController(PlatformService platformService) {
        this.platformService = platformService;
    }

    @PostMapping("/signup")
    public AuthDtos.UserResponse signUp(@Valid @RequestBody AuthDtos.SignUpRequest request) {
        return platformService.signUp(request);
    }

    @PostMapping("/signin")
    public AuthDtos.UserResponse signIn(@Valid @RequestBody AuthDtos.SignInRequest request) {
        return platformService.signIn(request);
    }
}
