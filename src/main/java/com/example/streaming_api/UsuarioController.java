package com.example.streaming_api;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public Usuario salvarUsuario(@RequestBody Usuario usuario) {
        return usuarioService.salvarUsuario(usuario);
    }

    @PostMapping("/filmes")
    public Filme salvarFilme(@RequestBody Filme filme) {
        return usuarioService.salvarFilme(filme);
    }

    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioService.listarUsuarios();
    }

    @GetMapping("/filmes")
    public List<Filme> listarFilmes() {
        return usuarioService.listarFilmes();
    }

    @PostMapping("/{usuarioId}/assistir/{filmeId}")
    public String assistirFilme(@PathVariable Long usuarioId,
                                @PathVariable Long filmeId) {

        usuarioService.assistirFilme(usuarioId, filmeId);

        return "Filme registrado no histórico.";
    }

    @GetMapping("/{usuarioId}/historico")
    public List<Historico> listarHistorico(@PathVariable Long usuarioId) {
        return usuarioService.listarHistorico(usuarioId);
    }
}