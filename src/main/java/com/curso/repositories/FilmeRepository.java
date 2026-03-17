package com.curso.repositories;

import com.curso.domains.Filme;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FilmeRepository extends JpaRepository<Filme, Integer> {

    Page<Filme> findByDiretor_Id(Integer diretorId, Pageable pageable);
    Page<Filme> findByEstudio_Id(Integer estudioId, Pageable pageable);
    Page<Filme> findByDiretor_IdAndEstudio_Id(Integer diretorId, Integer estudioId, Pageable pageable);
    Optional<Filme> findByCodigoFilme(String codigoFilme);
    boolean existsByDiretor_Id(Integer diretorId);
    boolean existsByEstudio_Id(Integer estudioId);
}