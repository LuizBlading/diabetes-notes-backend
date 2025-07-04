package com.example.diabetes_notes.enums;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public enum TipoGlicemia {
    ANTES_CAFE(1),
    DEPOIS_CAFE(2),
    ANTES_ALMOCO(3),
    DEPOIS_ALMOCO(4),
    ANTES_LANCHE(5),
    DEPOIS_LANCHE(6),
    ANTES_JANTA(7),
    DEPOIS_JANTA(8),
    AO_DORMIR(9),
    ANTES_ATIVIDADE_FISICA(10),
    DEPOIS_ATIVIDADE_FISICA(11),
    MADRUGADA(12),
    OUTRO(13);

    private final int id;

    private static final Map<Integer, TipoGlicemia> ID_MAP = new HashMap<>();

    static {
        for(TipoGlicemia tipo : values()) {
            ID_MAP.put(tipo.getValor(), tipo);
        }
    }

    TipoGlicemia(int id) {
        this.id = id;
    }

    public int getValor() {
        return id;
    }

    public static TipoGlicemia findTipoGlicemiaById(int id) {
        TipoGlicemia tipo = ID_MAP.get(id);

        if(Objects.isNull(tipo)) {
            throw new IllegalArgumentException("TipoGlicemia não encontrado para o id: " + id);
        }

        return tipo;
    }
}
