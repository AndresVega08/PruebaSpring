package com.polizas.pruebaApi.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/core-mock")
public class CoreMockController {

    @PostMapping("/evento")
    public void registrarEvento(@RequestBody Map<String, Object> body) {

        System.out.println("Evento enviado al CORE: " + body);
    }
}
