package mx.edu.utez.Musica_Recupera.controller;

import mx.edu.utez.Musica_Recupera.dto.CancionesDto;
import mx.edu.utez.Musica_Recupera.model.Canciones;
import mx.edu.utez.Musica_Recupera.repository.CancionesRepository;
import mx.edu.utez.Musica_Recupera.service.CancionesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/canciones")
@CrossOrigin(origins = "*")
public class CancionesController {

    private final CancionesRepository cancionesRepository;
    CancionesService cancionesService;

    public CancionesController(CancionesRepository cancionesRepository, CancionesService cancionesService) {
        this.cancionesRepository = cancionesRepository;
        this.cancionesService = cancionesService;
    }

    @GetMapping("")
    public List<Canciones> findAll() {
        return cancionesRepository.findAll();
    }

    @PostMapping("")
    public ResponseEntity<Object> create(@RequestBody CancionesDto dto) {
        Map<String, Object> map = cancionesService.createCanciones(dto);

        System.out.println(dto.getNombre());
        System.out.println(dto.getCantante());
        System.out.println(dto.getAutor());
        System.out.println(dto.getDuracion());
        System.out.println(dto.getIdGenero());

        return new ResponseEntity<>(map, HttpStatus.CREATED);

    }
}
