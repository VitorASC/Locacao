package com.curso.domains;

import com.curso.domains.enums.Estado;
import com.curso.infra.EstadoConverter;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "filme")
@SequenceGenerator(
        name = "seq_filme",
        sequenceName = "seq_filme",
        allocationSize = 1
)
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_filme")
    private Integer id;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String titulo;

    @NotBlank
    @Column(name = "codigo_filme", nullable = false, length = 20, unique = true)
    private String codigoFilme;

    @NotNull
    @Column(nullable = false)
    private Integer duracaoMinutos;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(nullable = false)
    private LocalDate dataAquisicao = LocalDate.now();

    @NotNull
    @Digits(integer = 15, fraction = 3)
    @Column(precision = 18, scale = 3, nullable = false)
    private BigDecimal valorCompra;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idestudio", nullable = false)
    @JsonBackReference
    private Estudio estudio;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "iddiretor", nullable = false)
    @JsonBackReference
    private Diretor diretor;

    @Convert(converter = EstadoConverter.class)
    @Column(name = "estado", nullable = false)
    private Estado estado;

    @JsonManagedReference
    @OneToMany(
            mappedBy = "filme",
            cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            orphanRemoval = false,
            fetch = FetchType.LAZY
    )
    @OrderBy("observacao ASC")
    private List<ControleLocacao> controleLocacoes = new ArrayList<>();

    public Filme() {
        this.valorCompra = BigDecimal.ZERO;
    }

    public Filme(Integer id, String titulo, String codigoFilme, Integer duracaoMinutos,
                 LocalDate dataAquisicao, BigDecimal valorCompra,
                 Estudio estudio, Diretor diretor, Estado estado) {
        this.id = id;
        this.titulo = titulo;
        this.codigoFilme = codigoFilme;
        this.duracaoMinutos = duracaoMinutos;
        this.dataAquisicao = dataAquisicao;
        this.valorCompra = valorCompra != null ? valorCompra : BigDecimal.ZERO;
        this.estudio = estudio;
        this.diretor = diretor;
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
    public LocalDate getDataAquisicao() {
        return dataAquisicao;
    }
    public void setDataAquisicao(LocalDate dataAquisicao) {
        this.dataAquisicao = dataAquisicao;
    }
    public BigDecimal getValorCompra() {
        return valorCompra;
    }
    public void setValorCompra(BigDecimal valorCompra) {
        this.valorCompra = valorCompra;
    }
    public Estudio getEstudio() {
        return estudio;
    }
    public void setEstudio(Estudio estudio) {
        this.estudio = estudio;
    }
    public Diretor getDiretor() {
        return diretor;
    }
    public void setDiretor(Diretor diretor) {
        this.diretor = diretor;
    }
    public Estado getEstado() {
        return estado;
    }
    public void setEstado(Estado estado) {
        this.estado = estado;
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
        c.setFilme(this);
    }
    public void removeControleLocacao(ControleLocacao c) {
        if (c == null) return;
        controleLocacoes.remove(c);
        if (c.getFilme() == this) c.setFilme(null);
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Filme filme = (Filme) o;
        return Objects.equals(id, filme.id) &&
                Objects.equals(codigoFilme, filme.codigoFilme);
    }
    @Override
    public int hashCode() {
        return Objects.hash(id, codigoFilme);
    }
}