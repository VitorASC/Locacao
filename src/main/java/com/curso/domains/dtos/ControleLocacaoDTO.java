package com.curso.domains.dtos;

import jakarta.validation.constraints.*;

public class ControleLocacaoDTO {
    public interface Create {}
    public interface Update {}

    @Null(groups = Create.class, message = "Id deve ser omitido na criação")
    @NotNull(groups = Update.class, message = "Id é obrigatório na atualização")
    private Integer id;

    @NotBlank(message = "Comentário é obrigatório")
    @Size(max = 400, message = "Comentário deve ter, no máximo, 400 caracteres")
    private String comentario;

    @NotNull(message = "Leitor é obrigatório")
    private Integer ClienteId;

    @NotNull(message = "Livro é obragtória")
    private Integer FilmeId;

    @Min(value = 0, message = "Status inválido: use 0 (NÃO LIDO), 1 (LENDO), 2 (LIDO)")
    @Max(value = 4, message = "Status inválido: use 0 (NÃO LIDO), 1 (LENDO), 2 (LIDO)")
    private int Status;

    public ControleLocacaoDTO() {}

    public ControleLocacaoDTO(Integer id, String comentario, Integer leitorId, Integer livroId, int status) {
        this.id = id;
        this.comentario = comentario;
        this.ClienteId = leitorId;
        this.FilmeId = livroId;
        Status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Integer getClienteId() {
        return ClienteId;
    }

    public void setClienteId(Integer ClienteId) {
        this.ClienteId = ClienteId;
    }

    public Integer getFilmeId() {
        return FilmeId;
    }

    public void setFilmeId(Integer FilmeId) {
        this.FilmeId = FilmeId;
    }

    public int getStatus() {
        return Status;
    }

    public void setStatus(int status) {
        Status = status;
    }
}
