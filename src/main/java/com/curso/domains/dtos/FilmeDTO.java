package com.curso.domains.dtos;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class FilmeDTO {

    public interface Create {}
    public interface Update {}

    @Null(groups = Create.class, message = "Id deve ser omitido na criação")
    @NotNull(groups = Update.class, message = "Id é obrigatório na atualização")
    private Integer id;

    @NotBlank(message = "Título é obrigatório")
    @Size(max = 120, message = "Título deve ter, no máximo, 120 caracteres")
    private String titulo;

    @NotBlank(message = "Código do Filme é obrigatório")
    @Size(max = 20, message = "Código do Filme deve ter, no máximo, 20 caracteres")
    private String codigoFilme;

    @NotNull(message = "Duração é obrigatória")
    private Integer duracaoMinutos;

    @NotNull(message = "Valor da Compra é obrigatório")
    @Digits(integer = 12, fraction = 2, message = "Valor da Compra deve ter, no máximo, 12 casas inteiras e 2 decimais")
    @PositiveOrZero(message = "Valor da Compra não pode ser negativo")
    private BigDecimal valorCompra;

    @NotNull(message = "Diretor é obrigatório")
    private Integer diretorId;

    @NotNull(message = "Estúdio é obrigatório")
    private Integer estudioId;

    @Min(value = 0, message = "Estado inválido: use 0 (NOVO), 1 (BOM), 2 (RISCADO), 3 (DANIFICADO)")
    @Max(value = 3, message = "Estado inválido: use 0 (NOVO), 1 (BOM), 2 (RISCADO), 3 (DANIFICADO)")
    private int estado;

    public FilmeDTO() {}

    public FilmeDTO(Integer id, String titulo, String codigoFilme, Integer duracaoMinutos,
                    BigDecimal valorCompra, Integer diretorId, Integer estudioId, int estado) {
        this.id = id;
        this.titulo = titulo;
        this.codigoFilme = codigoFilme;
        this.duracaoMinutos = duracaoMinutos;
        this.valorCompra = valorCompra;
        this.diretorId = diretorId;
        this.estudioId = estudioId;
        this.estado = estado;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getCodigoFilme() {
        return codigoFilme;
    }
    public void setCodigoFilme(String codigoFilme) {
        this.codigoFilme = codigoFilme;
    }
    public Integer getDuracaoMinutos() {
        return duracaoMinutos;
    }
    public void setDuracaoMinutos(Integer duracaoMinutos) {
        this.duracaoMinutos = duracaoMinutos;
    }
    public BigDecimal getValorCompra() {
        return valorCompra;
    }
    public void setValorCompra(BigDecimal valorCompra) {
        this.valorCompra = valorCompra;
    }
    public Integer getDiretorId() {
        return diretorId;
    }
    public void setDiretorId(Integer diretorId) {
        this.diretorId = diretorId;
    }
    public Integer getEstudioId() {
        return estudioId;
    }
    public void setEstudioId(Integer estudioId) {
        this.estudioId = estudioId;
    }
    public int getEstado() {
        return estado;
    }
    public void setEstado(int estado) {
        this.estado = estado;
    }
}