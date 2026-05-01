package com.portifolio.imobiliaria.service;

import com.portifolio.imobiliaria.dto.LoginRequestDTO;
import com.portifolio.imobiliaria.dto.RegisterDTO;
import com.portifolio.imobiliaria.entity.Role;
import com.portifolio.imobiliaria.entity.Usuario;
import com.portifolio.imobiliaria.repository.UsuarioRepository;
import com.portifolio.imobiliaria.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository repository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    // 🔐 LOGIN (já está certo)
    public String login(LoginRequestDTO dto) {

        Usuario user = repository.findByEmail(dto.email())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!passwordEncoder.matches(dto.password(), user.getPassword())) {
            throw new RuntimeException("Senha inválida");
        }

        return jwtService.gerarToken(user.getEmail());
    }

    // 🆕 CADASTRO (FALTAVA ISSO)
    public void register(RegisterDTO dto) {

        Usuario user = new Usuario();

        user.setEmail(dto.email());

        // 🔥 AQUI É O MAIS IMPORTANTE
        user.setPassword(passwordEncoder.encode(dto.password()));

        user.setRole(Role.CLIENTE);

        repository.save(user);
    }
}