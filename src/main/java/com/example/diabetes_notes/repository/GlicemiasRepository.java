package com.example.diabetes_notes.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.diabetes_notes.entities.Glicemias;


public interface GlicemiasRepository extends JpaRepository<Glicemias, Integer>{
    
    @Query("select g from Glicemias g where g.dtGlicemia >= :dataMinima ")
    Page<Glicemias> findByDias(@Param("dataMinima") LocalDateTime dataMinima, Pageable pageable);

    List<Glicemias> findByDtGlicemia(LocalDateTime dtGlicemia);
}
