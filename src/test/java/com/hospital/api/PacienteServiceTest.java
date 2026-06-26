package com.hospital.api;

import com.hospital.api.dto.PacienteRequestDTO;
import com.hospital.api.dto.PacienteResponseDTO;
import com.hospital.api.entity.Paciente;
import com.hospital.api.exception.ResourceNotFoundException;
import com.hospital.api.repository.PacienteRepository;
import com.hospital.api.service.PacienteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PacienteServiceTest {

    @Mock
    private PacienteRepository pacienteRepository;

    @InjectMocks
    private PacienteService pacienteService;

    private Paciente paciente;
    private PacienteRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        paciente = new Paciente("João Silva", "12345678901", LocalDate.of(1985, 3, 15), "11999999999");
        paciente.setId(1L);

        requestDTO = new PacienteRequestDTO();
        requestDTO.setNome("João Silva");
        requestDTO.setCpf("12345678901");
        requestDTO.setDataNascimento(LocalDate.of(1985, 3, 15));
        requestDTO.setTelefone("11999999999");
    }

    @Test
    void testCadastrarPaciente() {
        when(pacienteRepository.save(any(Paciente.class))).thenReturn(paciente);

        PacienteResponseDTO response = pacienteService.cadastrar(requestDTO);

        assertNotNull(response);
        assertEquals("João Silva", response.getNome());
        assertEquals("12345678901", response.getCpf());
        verify(pacienteRepository, times(1)).save(any(Paciente.class));
    }

    @Test
    void testBuscarPorId() {
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));

        PacienteResponseDTO response = pacienteService.buscarPorId(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("João Silva", response.getNome());
    }

    @Test
    void testBuscarPorIdNotFound() {
        when(pacienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> pacienteService.buscarPorId(99L));
    }

    @Test
    void testListarPacientes() {
        when(pacienteRepository.findAll()).thenReturn(List.of(paciente));

        List<PacienteResponseDTO> response = pacienteService.listar();

        assertEquals(1, response.size());
        assertEquals("João Silva", response.get(0).getNome());
    }

    @Test
    void testRemoverPaciente() {
        when(pacienteRepository.existsById(1L)).thenReturn(true);

        pacienteService.remover(1L);

        verify(pacienteRepository, times(1)).deleteById(1L);
    }

    @Test
    void testRemoverPacienteNotFound() {
        when(pacienteRepository.existsById(99L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> pacienteService.remover(99L));
    }
}
