package com.example.streaming_api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class UsuarioControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @BeforeEach
    void prepararBanco() {
        usuarioRepository.deleteAll();

        Usuario usuario = new Usuario(
                1L,
                "Maria",
                25,
                true,
                false,
                PerfilUsuario.ADULTO,
                Plano.PREMIUM
        );

        usuarioRepository.save(usuario);
    }

    @Test
    void deveRetornarListaDeUsuarios() throws Exception {
        String url = "http://localhost:" + port + "/usuarios";

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> resposta = client.send(request, HttpResponse.BodyHandlers.ofString());

        assertEquals(200, resposta.statusCode());
        assertTrue(resposta.body().contains("Maria"));
    }
}