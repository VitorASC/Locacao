package com.curso.domains;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

@Entity
@Table(name="estudio")
@SequenceGenerator(
        name = "seq_estudio",
        sequenceName = "seq_estudio",
        allocationSize = 1
)

public class Estudio {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_estudio")
    private Integer id;

    @NotBlank
    @Column(nullable = false, length = 14)
    private String cnpj;

    @NotBlank
    @Column(nullable = false, length = 120)
    private String nomeEstudio;

    @JsonManagedReference
    @OneToMany(
            mappedBy = "estudio",
            cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            orphanRemoval = false,
            fetch = FetchType.LAZY
    )
    @OrderBy("titulo ASC")
    private List<Filme> filmes = new ArrayList<>();

    public Estudio() {
    }

    public Estudio(Integer id, String cnpj, String nomeEstudio) {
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
    public List<Filme> getFilmes() {
        return filmes;
    }
    public void setFilmes(List<Filme> filmes) {
        this.filmes = filmes;
    }
    public void addFilme(Filme f){
        if (f == null) return;
        filmes.add(f);
        f.setEstudio(this);
    }
    public void removeFilme(Filme f){
        if (f == null) return;
        filmes.remove(f);
        if (f.getEstudio() == this) f.setEstudio(null);
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Estudio estudio = (Estudio) o;
        return Objects.equals(id, estudio.id) &&
                Objects.equals(cnpj, estudio.cnpj) &&
                Objects.equals(nomeEstudio, estudio.nomeEstudio);
    }
    @Override
    public int hashCode() {
        return Objects.hash(id, cnpj, nomeEstudio);
    }
}