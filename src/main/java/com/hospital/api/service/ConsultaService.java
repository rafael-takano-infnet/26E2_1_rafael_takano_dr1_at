package com.hospital.api.service;

import com.hospital.api.dto.ConsultaRequestDTO;
import com.hospital.api.dto.ConsultaResponseDTO;
import com.hospital.api.entity.Consulta;
import com.hospital.api.entity.Medico;
import com.hospital.api.entity.Paciente;
import com.hospital.api.exception.ResourceNotFoundException;
import com.hospital.api.repository.ConsultaRepository;
import com.hospital.api.repository.MedicoRepository;
import com.hospital.api.repository.PacienteRepository;
import org.springframework.stereotype.Service;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public ConsultaService(ConsultaRepository consultaRepository,
                           PacienteRepository pacienteRepository,
                           MedicoRepository medicoRepository) {
        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    public ConsultaResponseDTO cadastrar(ConsultaRequestDTO request) {
        Paciente paciente = pacienteRepository.findById(request.getPacienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Paciente não encontrado com ID: " + request.getPacienteId()));
        Medico medico = medicoRepository.findById(request.getMedicoId())
                .orElseThrow(() -> new ResourceNotFoundException("Médico não encontrado com ID: " + request.getMedicoId()));

        Consulta consulta = new Consulta();
        consulta.setDataConsulta(request.getDataConsulta());
        consulta.setObservacoes(request.getObservacoes());
        consulta.setPaciente(paciente);
        consulta.setMedico(medico);

        return ConsultaResponseDTO.fromEntity(consultaRepository.save(consulta));
    }
}
