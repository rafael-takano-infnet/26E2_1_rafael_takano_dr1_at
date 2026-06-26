package com.hospital.api.repository;

import com.hospital.api.entity.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long> {

    @Query("SELECT m FROM Medico m LEFT JOIN FETCH m.consultas ORDER BY SIZE(m.consultas) DESC")
    List<Medico> findMedicosByQuantidadeConsultasDesc();
}
