package com.curso.domains.enums;

public enum Estado {
    NOVO(0, "NOVO"), BOM(1, "BOM"), RISCADO(2, "RISCADO"), DANIFICADO(3, "DANIFICADO");

    private Integer id;
    private String descricao;

    Estado(Integer id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public static Estado toEnum(Integer id) {
        if (id == null) return null;
        for (Estado Estado : Estado.values()) {
            if (id.equals(Estado.getId())) {
                return Estado;
            }
        }
        throw new IllegalArgumentException("Estado inválida!");
    }
}