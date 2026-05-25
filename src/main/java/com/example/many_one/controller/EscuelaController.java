package com.example.many_one.controller;

import com.example.many_one.dto.ApiResponse;
import com.example.many_one.service.EscuelaService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/escuelas")
public class EscuelaController {

    final EscuelaService escuelaService;
    public EscuelaController(EscuelaService escuelaService) {
        this.escuelaService = escuelaService;
    }

    @GetMapping
    public String index() {
        return "escuelas/esc";
    }
    @GetMapping("/listar")
    public ResponseEntity<ApiResponse> listar() {
        return ResponseEntity.ok(
                ApiResponse.ok("Datos: ",escuelaService.readAll())
        );
    }
}
