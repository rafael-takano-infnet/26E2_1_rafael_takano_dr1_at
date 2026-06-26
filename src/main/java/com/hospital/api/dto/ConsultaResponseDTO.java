package com.hospital.api.dto;

import com.hospital.api.entity.Consulta;
import java.time.LocalDateTime;

public class ConsultaResponseDTO {

    private Long id;
    private LocalDateTime dataConsulta;
    private String observacoes;
    private Long pacienteId;
    private String pacienteNome;
    private Long medicoId;
    private String medicoNome;

    public static ConsultaResponseDTO fromEntity(Consulta consulta) {
        ConsultaResponseDTO dto = new ConsultaResponseDTO();
        dto.setId(consulta.getId());
        dto.setDataConsulta(consulta.getDataConsulta());
        dto.setObservacoes(consulta.getObservacoes());
        dto.setPacienteId(consulta.getPaciente().getId());
        dto.setPacienteNome(consulta.getPaciente().getNome());
        dto.setMedicoId(consulta.getMedico().getId());
        dto.setMedicoNome(consulta.getMedico().getNome());
        return dto;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getDataConsulta() { return dataConsulta; }
    public void setDataConsulta(LocalDateTime dataConsulta) { this.dataConsulta = dataConsulta; }
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }
    public String getPacienteNome() { return pacienteNome; }
    public void setPacienteNome(String pacienteNome) { this.pacienteNome = pacienteNome; }
    public Long getMedicoId() { return medicoId; }
    public void setMedicoId(Long medicoId) { this.medicoId = medicoId; }
    public String getMedicoNome() { return medicoNome; }
    public void setMedicoNome(String medicoNome) { this.medicoNome = medicoNome; }
}
