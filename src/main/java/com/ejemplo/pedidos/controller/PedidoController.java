package com.ejemplo.pedidos.controller;

import com.ejemplo.pedidos.model.Pedido;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
public class PedidoController {

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/pedidos")
    public List<Pedido> obtenerPedidos() {
        // Consumimos el microservicio de usuarios
        String url = "http://localhost:8081/usuarios";
        List<Map<String, Object>> usuarios = Arrays.asList(
                restTemplate.getForObject(url, Map[].class)
        );

        return List.of(
                new Pedido(101, usuarios.get(0).get("nombre").toString(), "Café"),
                new Pedido(102, usuarios.get(1).get("nombre").toString(), "Libro")
        );
    }
}
