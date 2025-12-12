package mx.edu.utez.Musica_Recupera.repository;

import mx.edu.utez.Musica_Recupera.model.Canciones;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CancionesRepository extends JpaRepository<Canciones, Long> {

}
