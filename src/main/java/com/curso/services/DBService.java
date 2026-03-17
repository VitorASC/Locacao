package com.curso.services;

import com.curso.domains.*;
import com.curso.domains.enums.Estado;
import com.curso.domains.enums.Status;
import com.curso.repositories.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class DBService {

    @Autowired
    private DiretorRepository diretorRepo;

    @Autowired
    private EstudioRepository estudioRepo;

    @Autowired
    private FilmeRepository filmeRepo;

    @Autowired
    private ClienteRepository clienteRepo;

    @Autowired
    private ControleLocacaoRepository controleLocacaoRepo;

    @Transactional
    public void initDB() {

        Diretor diretor01 = new Diretor(null, "Steven Spielberg", "12345678901");
        Diretor diretor02 = new Diretor(null, "Christopher Nolan", "98765432100");

        Estudio estudio01 = new Estudio(null, "11111111000111", "Universal Studios");
        Estudio estudio02 = new Estudio(null, "22222222000122", "Warner Bros");

        Filme filme01 = new Filme(null, "Jurassic Park", "FILME001", 120,
                LocalDate.now(), new BigDecimal("50"), estudio01, diretor01, Estado.NOVO);

        Filme filme02 = new Filme(null, "Inception", "FILME002", 150,
                LocalDate.now(), new BigDecimal("60"), estudio02, diretor02, Estado.BOM);

        Cliente cliente01 = new Cliente(null, "Vitor Antonio");
        Cliente cliente02 = new Cliente(null, "Maria Clara");

        ControleLocacao locacao01 = new ControleLocacao(null,
                "Filme excelente, recomendo!",
                LocalDate.now(),
                cliente01,
                filme01,
                Status.ASSISTIDO);

        ControleLocacao locacao02 = new ControleLocacao(null,
                "Muito bom, quero assistir novamente",
                LocalDate.now(),
                cliente02,
                filme02,
                Status.ASSISTIDO);

        diretorRepo.save(diretor01);
        diretorRepo.save(diretor02);

        estudioRepo.save(estudio01);
        estudioRepo.save(estudio02);

        filmeRepo.save(filme01);
        filmeRepo.save(filme02);

        clienteRepo.save(cliente01);
        clienteRepo.save(cliente02);

        controleLocacaoRepo.save(locacao01);
        controleLocacaoRepo.save(locacao02);
    }
}