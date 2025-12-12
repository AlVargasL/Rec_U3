package mx.edu.utez.Musica_Recupera.repository;

import mx.edu.utez.Musica_Recupera.model.GenerosMusicales;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GenerosMusicalesRepository extends JpaRepository<GenerosMusicales, Long> {
    @Override
    boolean existsById(Long aLong);
}
