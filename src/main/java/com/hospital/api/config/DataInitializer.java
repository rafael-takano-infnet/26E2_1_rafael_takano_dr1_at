package com.hospital.api.config;

import com.hospital.api.entity.Medico;
import com.hospital.api.entity.Paciente;
import com.hospital.api.repository.MedicoRepository;
import com.hospital.api.repository.PacienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;

    public DataInitializer(MedicoRepository medicoRepository, PacienteRepository pacienteRepository) {
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
    }

    @Override
    public void run(String... args) {
        if (medicoRepository.count() == 0) {
            medicoRepository.save(new Medico("Dr. Carlos", "CRM12345", "Cardiologista"));
            medicoRepository.save(new Medico("Dra. Ana", "CRM67890", "Ortopedista"));
        }

        if (pacienteRepository.count() == 0) {
            pacienteRepository.save(new Paciente("João Silva", "12345678901", LocalDate.of(1985, 3, 15), "11999999999"));
            pacienteRepository.save(new Paciente("Maria Oliveira", "98765432101", LocalDate.of(1990, 7, 22), "11988888888"));
        }
    }
}
