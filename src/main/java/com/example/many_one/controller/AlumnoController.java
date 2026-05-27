package com.example.many_one.controller;

import com.example.many_one.dto.ApiResponse;
import com.example.many_one.service.AlumnoService;
import com.example.many_one.service.EscuelaService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/alumnos")
public class AlumnoController
{
    final AlumnoService alumnoService;

    public AlumnoController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }


    @GetMapping
    public String index() {
        return "alumnos/alum";
    }
    @GetMapping("/listar")
    public ResponseEntity<ApiResponse> listar() {
        return ResponseEntity.ok(
                ApiResponse.ok("Datos: ",alumnoService.readAll())
        );
    }
}
