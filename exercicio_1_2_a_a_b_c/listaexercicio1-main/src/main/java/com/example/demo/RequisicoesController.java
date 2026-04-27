package com.example.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/exercicio2")
public class RequisicoesController {

    @GetMapping("/requisicao")
    public String requisicao(HttpServletRequest request) {

        String metodo = request.getMethod();
        String uri = request.getRequestURI();
        String url = request.getRequestURL().toString();
        String protocolo = request.getProtocol();

        String resultado = metodo + " -> " + uri + " -> " + url + " -> " + protocolo;

        return resultado;
    }

    @GetMapping("/cabecalhos")
    public String cabecalhos(HttpServletRequest request) {

        String host = request.getHeader("host");
        String agent = request.getHeader("User-Agent");

        return host + "<br>" + agent;
    }

    @GetMapping("/saudacao")
    public String saudacao(@RequestParam String nome) {
        return "Olá, " + nome + "!";
    }

}
