package com.curso.domains.dtos;

import jakarta.validation.constraints.*;

public class DiretorDTO {

    public interface Create {}
    public interface Update {}

    @Null(groups = Create.class, message = "Id deve ser omitido na criação")
    @NotNull(groups = Update.class, message = "Id é obrigatório na atualização")
    private Integer id;

    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 120, message = "Nome deve ter no máximo 120 caracteres")
    private String nome;

    @NotBlank(message = "Documento é obrigatório")
    @Size(max = 11, message = "Documento deve ter no máximo 11 caracteres")
    private String documento;

    public DiretorDTO() {}

    public DiretorDTO(Integer id, String nome, String documento) {
        this.id = id;
        this.nome = nome;
        this.documento = documento;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getDocumento() {
        return documento;
    }
    public void setDocumento(String documento) {
        this.documento = documento;
    }
    @Override
    public String toString() {
        return "DiretorDTO{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", documento='" + documento + '\'' +
                '}';
    }
}