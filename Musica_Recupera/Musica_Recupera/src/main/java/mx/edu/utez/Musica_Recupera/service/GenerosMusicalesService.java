package mx.edu.utez.Musica_Recupera.service;

import mx.edu.utez.Musica_Recupera.dto.GenerosMusicalesDto;
import mx.edu.utez.Musica_Recupera.model.GenerosMusicales;
import mx.edu.utez.Musica_Recupera.repository.GenerosMusicalesRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GenerosMusicalesService {

    private final GenerosMusicalesRepository generosMusicalesRepository;

    public GenerosMusicalesService (GenerosMusicalesRepository generosMusicalesRepository) {
        this.generosMusicalesRepository = generosMusicalesRepository;
    }

    public Map<String, Object> getAll(){
        Map<String, Object> map = new HashMap<>();
        List listGenerosMusicales = generosMusicalesRepository.findAll();

        map.put("listGenerosMusicales", listGenerosMusicales);
        map.put("mensaje", "Resultado exitoso");
        return map;
    }

    public Map<String, Object> create(GenerosMusicalesDto dto) {
        Map<String, Object> map = new HashMap<>();

        GenerosMusicales generos = new  GenerosMusicales();
        generos.setNombre(dto.getNombre());
        generos.setDescripcion(dto.getDescripcion());

        generosMusicalesRepository.save(generos);
        map.put("mensaje", "Se ha producido un genero");
        return map;
    }
}
