package com.curso.domains;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

@Entity
@Table(name="diretor")
@SequenceGenerator(
        name = "seq_diretor",
        sequenceName = "seq_diretor",
        allocationSize = 1
)

public class Diretor {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_diretor")
    private Integer id;

    @NotBlank
    @Column(nullable = false, length = 120)
    private String nome;

    @NotBlank
    @Column(nullable = false, length = 11)
    private String documento;

    @JsonManagedReference
    @OneToMany(
            mappedBy = "diretor",
            cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            orphanRemoval = false,
            fetch = FetchType.LAZY
    )
    @OrderBy("titulo ASC")
    private List<Filme> filmes = new ArrayList<>();

    public Diretor() {
    }

    public Diretor(Integer id, String nome, String documento) {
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
    public List<Filme> getFilmes() {
        return filmes;
    }
    public void setFilmes(List<Filme> filmes) {
        this.filmes = filmes;
    }
    public void addFilme(Filme f){
        if (f == null) return;
        filmes.add(f);
        f.setDiretor(this);
    }
    public void removeFilme(Filme f){
        if (f == null) return;
        filmes.remove(f);
        if (f.getDiretor() == this) f.setDiretor(null);
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Diretor diretor = (Diretor) o;
        return Objects.equals(id, diretor.id) &&
                Objects.equals(nome, diretor.nome) &&
                Objects.equals(documento, diretor.documento);
    }
    @Override
    public int hashCode() {
        return Objects.hash(id, nome, documento);
    }
}