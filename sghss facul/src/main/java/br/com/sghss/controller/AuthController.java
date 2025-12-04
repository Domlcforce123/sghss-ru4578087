package br.com.sghss.controller;

import br.com.sghss.dto.AuthRequest;
import br.com.sghss.dto.AuthResponse;
import br.com.sghss.model.Usuario;
import br.com.sghss.repository.UsuarioRepository;
import br.com.sghss.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req) {
        if (usuarioRepository.findByEmail(req.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error","Email já cadastrado"));
        }
        Usuario u = new Usuario(req.getEmail(), passwordEncoder.encode(req.getSenha()));
        usuarioRepository.save(u);
        return ResponseEntity.ok(Map.of("message","Usuário registrado"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        var opt = usuarioRepository.findByEmail(req.getEmail());
        if (opt.isEmpty()) return ResponseEntity.status(401).body(Map.of("error","Credenciais inválidas"));
        Usuario u = opt.get();
        if (!passwordEncoder.matches(req.getSenha(), u.getSenha())) return ResponseEntity.status(401).body(Map.of("error","Credenciais inválidas"));
        String token = jwtUtil.generateToken(u.getEmail());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
