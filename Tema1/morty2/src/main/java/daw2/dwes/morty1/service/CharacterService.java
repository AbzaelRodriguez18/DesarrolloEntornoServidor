package daw2.dwes.morty1.service;

import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Episode;
import daw2.dwes.morty1.model.Gender;
import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.model.dto.CharacterDTO;
import daw2.dwes.morty1.repository.CharacterRepository;
import daw2.dwes.morty1.repository.EpisodeRepository;
import daw2.dwes.morty1.repository.LocationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CharacterService {

    private final CharacterRepository characterRepository;
    private final LocationRepository locationRepository;
    private final EpisodeRepository episodeRepository;

    public CharacterService(
            CharacterRepository characterRepository,
            LocationRepository locationRepository,
            EpisodeRepository episodeRepository) {

        this.characterRepository = characterRepository;
        this.locationRepository = locationRepository;
        this.episodeRepository = episodeRepository;
    }

    public List<Character> findAll() {
        return characterRepository.findAll();
    }

    public Character findById(Long id) {
        return characterRepository.findById(id).orElse(null);
    }

    public void Guardar(Character character) {
        characterRepository.save(character);
    }

    public void guardarDTO(CharacterDTO dto) {

        Character character;

        if (dto.getId() == null) {
            character = new Character();
        } else {
            character = findById(dto.getId());
            if (character == null) {
                throw new IllegalArgumentException("Personaje no encontrado");
            }
        }

        character.setName(dto.getName());
        character.setStatus(dto.getStatus());
        character.setSpecies(dto.getSpecies());
        character.setType(dto.getType());
        character.setGender(Gender.valueOf(dto.getGender()));
        character.setWeight(dto.getWeight());
        character.setHeight(dto.getHeight());

        Location location = locationRepository.findById(dto.getLocationId())
                .orElseThrow(() -> new IllegalArgumentException("Localización no encontrada"));

        character.setLocation(location);

        List<Episode> episodes = episodeRepository.findAllById(dto.getEpisodeIds());

        if (episodes.size() != dto.getEpisodeIds().size()) {
            throw new IllegalArgumentException("Algún episodio no existe");
        }

        character.setEpisodes(episodes);

        characterRepository.save(character);
    }

    public void borrarPersonaje(Long id) {
        characterRepository.deleteById(id);
    }

    public List<Character> obtenerPersonajesMasAltosQue(Double altura) {
        return characterRepository.encontrarPorAlturaMayorQue(altura);
    }

    public List<Character> obtenerPorNombreOLocation(String nombre, String nombreLocation) {
        return characterRepository.encontrarPornombreOLocation(
                nombre == null ? "" : nombre.trim(),
                nombreLocation == null ? "" : nombreLocation.trim()
        );
    }

    public List<Object[]> obtenerEstadisticasPersonajes() {
        return characterRepository.encontrarEstadisticasPersonajeUbicacionEpisodios();
    }
}
