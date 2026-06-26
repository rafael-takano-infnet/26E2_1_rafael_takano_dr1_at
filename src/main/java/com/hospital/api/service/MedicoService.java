package com.hospital.api.service;

import com.hospital.api.dto.MedicoRequestDTO;
import com.hospital.api.dto.MedicoResponseDTO;
import com.hospital.api.entity.Medico;
import com.hospital.api.repository.MedicoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicoService {

    private final MedicoRepository medicoRepository;

    public MedicoService(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    public MedicoResponseDTO cadastrar(MedicoRequestDTO request) {
        Medico medico = new Medico();
        medico.setNome(request.getNome());
        medico.setCrm(request.getCrm());
        medico.setEspecialidade(request.getEspecialidade());
        return MedicoResponseDTO.fromEntity(medicoRepository.save(medico));
    }

    public List<MedicoResponseDTO> listar() {
        return medicoRepository.findAll().stream()
                .map(MedicoResponseDTO::fromEntity)
                .toList();
    }

    public List<MedicoResponseDTO> listarMedicosComMaisConsultas() {
        return medicoRepository.findMedicosByQuantidadeConsultasDesc().stream()
                .map(MedicoResponseDTO::fromEntity)
                .toList();
    }
}
