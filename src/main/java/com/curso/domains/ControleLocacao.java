package com.curso.domains;

import com.curso.domains.enums.Status;
import com.curso.infra.StatusConverter;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "controle_locacao")
@SequenceGenerator(
        name = "seq_controleLocacao",
        sequenceName = "seq_controleLocacao",
        allocationSize = 1
)
public class ControleLocacao {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_controleLocacao")
    private Integer id;

    @NotBlank
    @Column(nullable = false, length = 400)
    private String observacao;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(nullable = false)
    private LocalDate dataLocacao = LocalDate.now();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idcliente", nullable = false)
    @JsonBackReference
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idfilme", nullable = false)
    @JsonBackReference
    private Filme filme;

    @Convert(converter = StatusConverter.class)
    @Column(name = "status", nullable = false)
    private Status status;

    public ControleLocacao() {
    }

    public ControleLocacao(Integer id, String observacao, LocalDate dataLocacao,
                           Cliente cliente, Filme filme, Status status) {
        this.id = id;
        this.observacao = observacao;
        this.dataLocacao = dataLocacao;
        this.cliente = cliente;
        this.filme = filme;
        this.status = status;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getObservacao() {
        return observacao;
    }
    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
    public LocalDate getDataLocacao() {
        return dataLocacao;
    }
    public void setDataLocacao(LocalDate dataLocacao) {
        this.dataLocacao = dataLocacao;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public Filme getFilme() {
        return filme;
    }
    public void setFilme(Filme filme) {
        this.filme = filme;
    }
    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status) {
        this.status = status;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ControleLocacao that = (ControleLocacao) o;
        return Objects.equals(id, that.id);
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}