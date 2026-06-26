package com.hospital.api;

import com.hospital.api.dto.MedicoRequestDTO;
import com.hospital.api.dto.MedicoResponseDTO;
import com.hospital.api.entity.Medico;
import com.hospital.api.repository.MedicoRepository;
import com.hospital.api.service.MedicoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MedicoServiceTest {

    @Mock
    private MedicoRepository medicoRepository;

    @InjectMocks
    private MedicoService medicoService;

    private Medico medico;
    private MedicoRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        medico = new Medico("Dr. Carlos", "CRM12345", "Cardiologista");
        medico.setId(1L);

        requestDTO = new MedicoRequestDTO();
        requestDTO.setNome("Dr. Carlos");
        requestDTO.setCrm("CRM12345");
        requestDTO.setEspecialidade("Cardiologista");
    }

    @Test
    void testCadastrarMedico() {
        when(medicoRepository.save(any(Medico.class))).thenReturn(medico);

        MedicoResponseDTO response = medicoService.cadastrar(requestDTO);

        assertNotNull(response);
        assertEquals("Dr. Carlos", response.getNome());
        assertEquals("CRM12345", response.getCrm());
        assertEquals("Cardiologista", response.getEspecialidade());
        verify(medicoRepository, times(1)).save(any(Medico.class));
    }

    @Test
    void testListarMedicos() {
        when(medicoRepository.findAll()).thenReturn(List.of(medico));

        List<MedicoResponseDTO> response = medicoService.listar();

        assertEquals(1, response.size());
        assertEquals("Dr. Carlos", response.get(0).getNome());
    }
}
