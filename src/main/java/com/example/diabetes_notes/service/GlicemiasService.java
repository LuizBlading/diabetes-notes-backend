package com.example.diabetes_notes.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.diabetes_notes.dto.GlicemiaRequest;
import com.example.diabetes_notes.entities.Glicemias;
import com.example.diabetes_notes.repository.GlicemiasRepository;

@Service
public class GlicemiasService {

    @Autowired GlicemiasRepository glicemiasRepository;

    public List<Glicemias> buscarGlicemias() {
        return glicemiasRepository.findAll();
    }

    public Page<Glicemias> buscarGlicemiasByDias(int dias) {

        Pageable pageable = PageRequest.of(0, 10, Sort.by("dtGlicemia").descending());
        LocalDateTime dataMinina = LocalDateTime.now().minusDays(dias);
        return glicemiasRepository.findByDias(dataMinina, pageable);
    }

    public void registrarGlicemia(GlicemiaRequest glicemiaRequest) {
        var glicemia = new Glicemias();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss:SSS");
        try {     
            glicemia.setValorGlicemia(glicemiaRequest.valorGlicemia());
            glicemia.setTipoGlicemia(glicemiaRequest.tipoGlicemia());
            glicemia.setDtGlicemia(LocalDateTime.parse(glicemiaRequest.dtGlicemia(), formatter));
            glicemia.setAnotacoes(glicemiaRequest.anotacoes());
    
            glicemiasRepository.save(glicemia);
        } catch (Exception e) {
            throw new RuntimeException("Ocorreu um erro ao tentar registrar glicemia, tente novamente mais tarde! " 
                + e.getMessage());
        }
    }

    public void registrarGlicemias(List<GlicemiaRequest> glicemiaRequestList) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss:SSS");
        try {     
            
            for (GlicemiaRequest g : glicemiaRequestList) {
                var glicemia = new Glicemias();
                glicemia.setValorGlicemia(g.valorGlicemia());
                glicemia.setTipoGlicemia(g.tipoGlicemia());
                glicemia.setDtGlicemia(LocalDateTime.parse(g.dtGlicemia(), formatter));
                glicemia.setAnotacoes(g.anotacoes());
                
                glicemiasRepository.save(glicemia);
            }
        } catch (Exception e) {
            throw new RuntimeException("Ocorreu um erro ao tentar registrar glicemia, tente novamente mais tarde! " 
                + e.getMessage());
        }
    }
}
// teste