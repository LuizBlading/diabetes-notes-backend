package com.example.diabetes_notes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.diabetes_notes.dto.GlicemiaRequest;
import com.example.diabetes_notes.entities.Glicemias;
import com.example.diabetes_notes.service.GlicemiasService;

@RestController
@RequestMapping("/glicemias")
public class GlicemiaController {

    @Autowired GlicemiasService glicemiasService;

    @GetMapping
    public ResponseEntity<List<Glicemias>> glicemias() {
        return new ResponseEntity<>(glicemiasService.buscarGlicemias(), HttpStatus.OK);
    }

    @GetMapping("/{dias}")
    public ResponseEntity<Page<Glicemias>> glicemiasByDias(@PathVariable int dias) {
        return new ResponseEntity<>(glicemiasService.buscarGlicemiasByDias(dias), HttpStatus.OK);
    }
    
    @PostMapping("/save")
    public ResponseEntity<?> salvarGlicemia(@RequestBody GlicemiaRequest glicemiaRequest) {
        
        glicemiasService.registrarGlicemia(glicemiaRequest);

        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PostMapping("/save/list")
    public ResponseEntity<?> salvarGlicemiaList(@RequestBody List<GlicemiaRequest> glicemiaRequestList) {
        
        glicemiasService.registrarGlicemias(glicemiaRequestList);

        return new ResponseEntity<>(HttpStatus.CREATED);
    }
}
