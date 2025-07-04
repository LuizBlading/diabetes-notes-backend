package com.example.diabetes_notes.dto;

import com.example.diabetes_notes.enums.TipoGlicemia;
import lombok.NonNull;

public record GlicemiaRequest(@NonNull Integer valorGlicemia, TipoGlicemia tipoGlicemia, String dtGlicemia, String anotacoes) {

}
