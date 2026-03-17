package com.curso.repositories;

import com.curso.domains.ControleLocacao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ControleLocacaoRepository extends JpaRepository<ControleLocacao, Integer> {

    Page<ControleLocacao> findByCliente_Id(Integer clienteId, Pageable pageable);
    Page<ControleLocacao> findByFilme_Id(Integer filmeId, Pageable pageable);
    Page<ControleLocacao> findByCliente_IdAndFilme_Id(Integer clienteId, Integer filmeId, Pageable pageable);
    Optional<ControleLocacao> findByObservacao(String observacao);
    boolean existsByCliente_Id(Integer clienteId);
    boolean existsByFilme_Id(Integer filmeId);
}