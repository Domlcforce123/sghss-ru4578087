package br.com.sghss.controller;

import br.com.sghss.model.Paciente;
import br.com.sghss.repository.PacienteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteRepository pacienteRepository;

    public PacienteController(PacienteRepository pacienteRepository) { this.pacienteRepository = pacienteRepository; }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody Paciente p) {
        if (pacienteRepository.findByCpf(p.getCpf()).isPresent()) return ResponseEntity.badRequest().body("CPF já cadastrado");
        Paciente saved = pacienteRepository.save(p);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping
    public List<Paciente> listar() { return pacienteRepository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Long id) {
        Optional<Paciente> p = pacienteRepository.findById(id);
        return p.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody Paciente dados) {
        Optional<Paciente> opt = pacienteRepository.findById(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        Paciente p = opt.get();
        p.setNome(dados.getNome()); p.setCpf(dados.getCpf()); p.setTelefone(dados.getTelefone());
        pacienteRepository.save(p);
        return ResponseEntity.ok(p);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        if (!pacienteRepository.existsById(id)) return ResponseEntity.notFound().build();
        pacienteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
