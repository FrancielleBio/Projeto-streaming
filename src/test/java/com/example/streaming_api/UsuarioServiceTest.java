package com.example.streaming_api;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private FilmeRepository filmeRepository;

    @Mock
    private HistoricoRepository historicoRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    @Test
    void deveRegistrarFilmeAssistido() {
        Usuario usuario = new Usuario(1L, "João", 25, true, false, PerfilUsuario.ADULTO, Plano.PREMIUM);

        Filme filme = new Filme(1L, "Matrix", 16, Genero.FICCAO, Plano.PREMIUM);

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(filmeRepository.findById(1L)).thenReturn(Optional.of(filme));

        usuarioService.assistirFilme(1L, 1L);

        verify(historicoRepository).save(any(Historico.class));
    }

    @Test
    void deveLancarExcecaoQuandoUsuarioNaoExiste() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(Exception.class, () -> {
            usuarioService.assistirFilme(99L, 1L);
        });
    }
}