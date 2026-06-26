package com.hospital.api.controller;

import com.hospital.api.dto.MedicoRequestDTO;
import com.hospital.api.dto.MedicoResponseDTO;
import com.hospital.api.service.MedicoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @PostMapping
    public ResponseEntity<MedicoResponseDTO> cadastrar(@Valid @RequestBody MedicoRequestDTO request) {
        MedicoResponseDTO response = medicoService.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<MedicoResponseDTO>> listar() {
        List<MedicoResponseDTO> response = medicoService.listar();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/top-consultas")
    public ResponseEntity<List<MedicoResponseDTO>> listarMedicosComMaisConsultas() {
        List<MedicoResponseDTO> response = medicoService.listarMedicosComMaisConsultas();
        return ResponseEntity.ok(response);
    }
}
