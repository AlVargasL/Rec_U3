package mx.edu.utez.Musica_Recupera.service;

import mx.edu.utez.Musica_Recupera.dto.CancionesDto;
import mx.edu.utez.Musica_Recupera.model.Canciones;
import mx.edu.utez.Musica_Recupera.repository.CancionesRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CancionesService {

    private final CancionesRepository cancionesRepository;

    public CancionesService(CancionesRepository cancionesRepository) {
        this.cancionesRepository = cancionesRepository;
    }

    public Map<String, Object> getAllCanciones(){
        Map<String, Object> map = new HashMap<>();
        List<Canciones> canciones = this.cancionesRepository.findAll();

        map.put("canciones", canciones);
        map.put("mensaje", "Resultado exitoso");
        return map;
    }

    public Map<String, Object> createCanciones(CancionesDto dto){
        Map<String, Object> map = new HashMap<>();

        if(dto.getGenerosMusicales() == null && dto.getGenerosMusicales().getId() == null){
            map.put("mensaje", "El genero no se encontro");
        }

        Canciones canciones = new Canciones();
        canciones.setNombre(dto.getNombre());
        canciones.setCantante(dto.getCantante());
        canciones.setAutor(dto.getAutor());
        canciones.setDuracion(dto.getDuracion());
        canciones.setIdGenero(dto.getIdGenero());

        cancionesRepository.save(canciones);
        map.put("mensaje", "Se creo una musica");
        return map;
    }
}
