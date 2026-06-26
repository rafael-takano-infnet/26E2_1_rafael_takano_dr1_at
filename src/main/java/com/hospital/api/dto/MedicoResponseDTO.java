package com.hospital.api.dto;

import com.hospital.api.entity.Medico;

public class MedicoResponseDTO {

    private Long id;
    private String nome;
    private String crm;
    private String especialidade;
    private Long totalConsultas;

    public static MedicoResponseDTO fromEntity(Medico medico) {
        MedicoResponseDTO dto = new MedicoResponseDTO();
        dto.setId(medico.getId());
        dto.setNome(medico.getNome());
        dto.setCrm(medico.getCrm());
        dto.setEspecialidade(medico.getEspecialidade());
        dto.setTotalConsultas((long) medico.getConsultas().size());
        return dto;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCrm() { return crm; }
    public void setCrm(String crm) { this.crm = crm; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public Long getTotalConsultas() { return totalConsultas; }
    public void setTotalConsultas(Long totalConsultas) { this.totalConsultas = totalConsultas; }
}
