package br.com.sghss.controller;

import br.com.sghss.model.Consulta;
import br.com.sghss.model.Paciente;
import br.com.sghss.repository.ConsultaRepository;
import br.com.sghss.repository.PacienteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;

    public ConsultaController(ConsultaRepository consultaRepository, PacienteRepository pacienteRepository) {
        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
    }

    public static class CriarConsultaDTO { public Long pacienteId; public String descricao; public String dataHora; }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody CriarConsultaDTO dto) {
        Optional<Paciente> opt = pacienteRepository.findById(dto.pacienteId);
        if (opt.isEmpty()) return ResponseEntity.badRequest().body("Paciente não encontrado");
        LocalDateTime dt = LocalDateTime.parse(dto.dataHora);
        Consulta c = new Consulta(dt, dto.descricao, opt.get());
        Consulta saved = consultaRepository.save(c);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping
    public List<Consulta> listar() { return consultaRepository.findAll(); }
}
