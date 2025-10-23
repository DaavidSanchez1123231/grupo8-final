package pe.edu.upn.grupo8.app.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PruebaController {
    @GetMapping("/api/hola")
    public String hola() {
        return "✅ API activa - Grupo 8";
    }
}
