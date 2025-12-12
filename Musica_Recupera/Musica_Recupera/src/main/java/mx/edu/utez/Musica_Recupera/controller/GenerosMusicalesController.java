package mx.edu.utez.Musica_Recupera.controller;

import mx.edu.utez.Musica_Recupera.dto.GenerosMusicalesDto;
import mx.edu.utez.Musica_Recupera.repository.GenerosMusicalesRepository;
import mx.edu.utez.Musica_Recupera.service.GenerosMusicalesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/generos_musicales")
@CrossOrigin(origins = "*")
public class GenerosMusicalesController {

    private final GenerosMusicalesRepository generosMusicalesRepository;
    GenerosMusicalesService generosMusicalesService;

    public GenerosMusicalesController(GenerosMusicalesRepository generosMusicalesRepository, GenerosMusicalesService generosMusicalesService) {
        this.generosMusicalesRepository = generosMusicalesRepository;
        this.generosMusicalesService = generosMusicalesService;
    }

    @GetMapping("")
    public ResponseEntity<Object> getAll(){
        Map<String, Object> map = generosMusicalesService.getAll();

        return new ResponseEntity<>(map, HttpStatus.OK);
    }

    @PostMapping("")
    public ResponseEntity<Object> create(@RequestBody GenerosMusicalesDto dto){
        Map<String, Object> map = generosMusicalesService.create(dto);

        System.out.println(dto.getNombre());
        System.out.println(dto.getDescripcion());
        return new ResponseEntity<>(map, HttpStatus.CREATED);
    }
}
