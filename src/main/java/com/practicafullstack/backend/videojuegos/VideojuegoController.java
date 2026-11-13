package com.practicafullstack.backend.videojuegos; 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController 
@RequestMapping("/api/videojuegos")
public class VideojuegoController {

    @GetMapping("/estado")
    public String comprobarServicio(){
        return "El servicio esta operativo y el endpoint funciona";
    }

    
}
