package com.example.streaming_api;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoricoRepository extends JpaRepository<Historico, Long> {

    List<Historico> findByUsuarioIdOrderByIdAsc(Long usuarioId);
}