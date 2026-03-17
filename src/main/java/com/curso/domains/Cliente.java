package com.curso.domains;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

@Entity
@Table(name = "cliente")
@SequenceGenerator(
        name = "seq_cliente",
        sequenceName = "seq_cliente",
        allocationSize = 1
)
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cliente")
    private Integer id;

    @NotBlank
    @Column(nullable = false, length = 120)
    private String nome;

    @JsonManagedReference
    @OneToMany(
            mappedBy = "cliente",
            cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            orphanRemoval = false,
            fetch = FetchType.LAZY
    )
    @OrderBy("observacao ASC")
    private List<ControleLocacao> controleLocacoes = new ArrayList<>();

    public Cliente() {
    }
    public Cliente(Integer id, String nome) {
        this.id = id;
        this.nome = nome;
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
    public List<ControleLocacao> getControleLocacoes() {
        return controleLocacoes;
    }
    public void setControleLocacoes(List<ControleLocacao> controleLocacoes) {
        this.controleLocacoes = controleLocacoes;
    }
    public void addControleLocacao(ControleLocacao c) {
        if (c == null) return;
        controleLocacoes.add(c);
        c.setCliente(this);
    }
    public void removeControleLocacao(ControleLocacao c) {
        if (c == null) return;
        controleLocacoes.remove(c);
        if (c.getCliente() == this) c.setCliente(null);
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(id, cliente.id) &&
                Objects.equals(nome, cliente.nome);
    }
    @Override
    public int hashCode() {
        return Objects.hash(id, nome);
    }
}