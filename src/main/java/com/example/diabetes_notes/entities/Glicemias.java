package com.example.diabetes_notes.entities;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.example.diabetes_notes.enums.TipoGlicemia;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "glicemias", schema = "glicemia")
public class Glicemias implements Serializable{
    
    @Id
    @GeneratedValue(generator = "glicemia.glicemias_seq", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "glicemia.glicemias_seq", sequenceName = "glicemia.glicemias_seq", allocationSize = 1)
    @Column(name = "id")
    private Integer id;

    @Column(name = "valor_glicemia")
    private Integer valorGlicemia;

    @Column(name = "tipo_glicemia")
    @Enumerated(EnumType.ORDINAL)
    private TipoGlicemia tipoGlicemia;

    @Column(name = "dt_glicemia")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dtGlicemia;

    @Column(name = "anotacoes")
    private String anotacoes;
}
