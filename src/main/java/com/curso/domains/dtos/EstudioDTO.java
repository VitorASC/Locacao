package com.curso.domains.dtos;

import jakarta.validation.constraints.*;

public class EstudioDTO {

    public interface Create {}
    public interface Update {}

    @Null(groups = Create.class, message = "Id deve ser omitido na criação")
    @NotNull(groups = Update.class, message = "Id é obrigatório na atualização")
    private Integer id;

    @NotBlank(message = "CNPJ é obrigatório")
    @Size(max = 14, message = "CNPJ deve ter no máximo 14 caracteres")
    private String cnpj;

    @NotBlank(message = "Nome do Estúdio é obrigatório")
    @Size(max = 120, message = "Nome do Estúdio deve ter no máximo 120 caracteres")
    private String nomeEstudio;

    public EstudioDTO() {}

    public EstudioDTO(Integer id, String cnpj, String nomeEstudio) {
        this.id = id;
        this.cnpj = cnpj;
        this.nomeEstudio = nomeEstudio;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getCnpj() {
        return cnpj;
    }
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    public String getNomeEstudio() {
        return nomeEstudio;
    }
    public void setNomeEstudio(String nomeEstudio) {
        this.nomeEstudio = nomeEstudio;
    }
    @Override
    public String toString() {
        return "EstudioDTO{" +
                "id=" + id +
                ", cnpj='" + cnpj + '\'' +
                ", nomeEstudio='" + nomeEstudio + '\'' +
                '}';
    }
}