package daw2.dwes.morty1.service;

import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.model.dto.LocationDTO;
import daw2.dwes.morty1.repository.CharacterRepository;
import daw2.dwes.morty1.repository.LocationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LocationService {

    private final LocationRepository repository;
    private final CharacterRepository characterRepository;

    public LocationService(
            LocationRepository repository,
            CharacterRepository characterRepository) {

        this.repository = repository;
        this.characterRepository = characterRepository;
    }

    public List<Location> findAll() {
        return repository.findAll();
    }

    public Location findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Transactional
    public void guardarDTO(LocationDTO dto) {

        Location location;

        if (dto.getId() == null) {
            location = new Location();
        } else {
            location = findById(dto.getId());

            if (location == null) {
                throw new IllegalArgumentException("Localización no encontrada");
            }
        }

        location.setName(dto.getName());
        location.setType(dto.getType());
        location.setDimension(dto.getDimension());

        // Desvincular los personajes anteriores
        for (Character character : location.getCharacters()) {
            character.setLocation(null);
        }

        location.getCharacters().clear();

        // Guardar primero la localización
        repository.save(location);

        // Añadir los personajes seleccionados
        if (dto.getCharacterIds() != null) {

            List<Character> characters =
                    characterRepository.findAllById(dto.getCharacterIds());

            if (characters.size() != dto.getCharacterIds().size()) {
                throw new IllegalArgumentException("Algún personaje no existe");
            }

            for (Character character : characters) {
                character.setLocation(location);
            }

            characterRepository.saveAll(characters);
        }
    }

    public void actualizarNombreUbicacion(Long id, String nuevoNombre) {
        Location ubicacion = findById(id);

        if (ubicacion != null) {
            ubicacion.setName(nuevoNombre);
            repository.save(ubicacion);
        }
    }

    public List<Location> obtenerUbicacionesConHumanos() {
        return repository.encontrarUbicacionesConHumanos();
    }
}
