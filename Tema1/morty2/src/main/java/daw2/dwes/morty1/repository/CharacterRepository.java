package daw2.dwes.morty1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import daw2.dwes.morty1.model.Character;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CharacterRepository extends JpaRepository<Character, Long> {
    @Query("SELECT c FROM Character c WHERE c.height > :altura")
    List<Character> encontrarPorAlturaMayorQue(@Param("altura") Double altura);

    @Query("SELECT c.name, l.name, SIZE(c.episodes) FROM Character c LEFT JOIN c.location l")
    List<Object[]> encontrarEstadisticasPersonajeUbicacionEpisodios();

    @Query("""
    SELECT c FROM Character c
    LEFT JOIN c.location l
    WHERE (:nombre = '' OR LOWER(c.name) LIKE LOWER(CONCAT(:nombre, '%')))
    AND (:nombreLocation = '' OR LOWER(l.name) LIKE LOWER(CONCAT(:nombreLocation, '%')))
""")
    List<Character> encontrarPornombreOLocation(
            @Param("nombre") String nombre,
            @Param("nombreLocation") String nombreLocation
    );
}

