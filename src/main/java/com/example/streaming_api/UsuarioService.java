package com.example.streaming_api;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final FilmeRepository filmeRepository;
    private final HistoricoRepository historicoRepository;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          FilmeRepository filmeRepository,
                          HistoricoRepository historicoRepository) {

        this.usuarioRepository = usuarioRepository;
        this.filmeRepository = filmeRepository;
        this.historicoRepository = historicoRepository;
    }

    public Usuario salvarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Filme salvarFilme(Filme filme) {
        return filmeRepository.save(filme);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public List<Filme> listarFilmes() {
        return filmeRepository.findAll();
    }

    public void assistirFilme(Long usuarioId, Long filmeId) {

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow();

        Filme filme = filmeRepository.findById(filmeId)
                .orElseThrow();

        Historico historico = new Historico(usuario, filme);

        historicoRepository.save(historico);
    }

    public List<Historico> listarHistorico(Long usuarioId) {
        return historicoRepository.findByUsuarioIdOrderByIdAsc(usuarioId);
    }
}