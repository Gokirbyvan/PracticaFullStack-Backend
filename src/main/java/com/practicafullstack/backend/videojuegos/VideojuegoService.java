
package com.practicafullstack.backend.videojuegos;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class VideojuegoService {

    private List<Videojuego> videojuegosList = new ArrayList<>();

    public List<Videojuego> obtenerTodos() {
        return videojuegosList;
    }

    public void addVideojuego(Videojuego videojuego){
        videojuegosList.add(videojuego);
        
    }

}
