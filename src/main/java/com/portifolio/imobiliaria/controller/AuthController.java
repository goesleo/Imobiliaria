package com.portifolio.imobiliaria.controller;

import com.portifolio.imobiliaria.dto.LoginRequestDTO;
import com.portifolio.imobiliaria.dto.RegisterDTO;
import com.portifolio.imobiliaria.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/login")
    public String login(@RequestBody LoginRequestDTO dto) {
        return service.login(dto);
    }
    @PostMapping("/register")
    public void register(@RequestBody RegisterDTO dto) {
        service.register(dto);
    }
}
