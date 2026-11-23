
package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.dto.CharacterBusquedaDTO;
import daw2.dwes.morty1.model.dto.CharacterDTO;
import daw2.dwes.morty1.service.CharacterService;
import daw2.dwes.morty1.service.LocationService;
import daw2.dwes.morty1.service.EpisodeService;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/characters")
public class CharacterController {

    private final CharacterService service;
    private final LocationService locationService;
    private final EpisodeService episodeService;

    public CharacterController(
            CharacterService service,
            LocationService locationService,
            EpisodeService episodeService) {

        this.service = service;
        this.locationService = locationService;
        this.episodeService = episodeService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("characters", service.findAll());
        model.addAttribute("CharacterBusquedaDTO", new CharacterBusquedaDTO());
        return "characters/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("character", service.findById(id));
        return "characters/detail";
    }

    @GetMapping("/delete/{id}")
    public String borrarPersonaje(@PathVariable Long id) {
        service.borrarPersonaje(id);
        return "redirect:/characters";
    }

    @GetMapping("/filtrar")
    public String filtro(Model model, @Valid @ModelAttribute("CharacterBusquedaDTO") CharacterBusquedaDTO dto) {
        model.addAttribute("characters", service.obtenerPorNombreOLocation(dto.getName(),dto.getNameLocation()));
        return "characters/list";
    }

    // FORMULARIO CREAR
    @GetMapping("/create")
    public String mostrarFormulario(Model model) {

        model.addAttribute("characterDTO", new CharacterDTO());
        cargarListas(model);

        return "characters/form";
    }

    // GUARDAR
    @PostMapping("/guardar")
    public String guardarFormulario(
            @Valid @ModelAttribute("characterDTO") CharacterDTO dto,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            cargarListas(model);
            return "characters/form";
        }

        service.guardarDTO(dto);

        return "redirect:/characters";
    }

    // FORMULARIO EDITAR
    @GetMapping("/edit/{id}")
    public String editarPersonaje(@PathVariable Long id, Model model) {

        Character character = service.findById(id);

        if (character == null) {
            return "redirect:/characters";
        }

        CharacterDTO dto = new CharacterDTO();

        dto.setId(character.getId());
        dto.setName(character.getName());
        dto.setStatus(character.getStatus());
        dto.setSpecies(character.getSpecies());
        dto.setType(character.getType());

        if (character.getGender() != null) {
            dto.setGender(character.getGender().name());
        }

        dto.setWeight(character.getWeight());
        dto.setHeight(character.getHeight());

        if (character.getLocation() != null) {
            dto.setLocationId(character.getLocation().getId());
        }

        dto.setEpisodeIds(
                character.getEpisodes().stream()
                        .map(episode -> episode.getId())
                        .toList()
        );

        model.addAttribute("characterDTO", dto);
        cargarListas(model);

        return "characters/form";
    }

    private void cargarListas(Model model) {
        model.addAttribute("locations", locationService.findAll());
        model.addAttribute("episodes", episodeService.findAll());
    }

    @GetMapping("/list")
    public String listarPersonajes(Model modelo) {
        modelo.addAttribute("characters",
                service.obtenerPersonajesMasAltosQue(1.70));
        return "characters/list";
    }

    @GetMapping("/stats")
    public String estadisticasPersonajes(Model modelo) {
        modelo.addAttribute("stats",
                service.obtenerEstadisticasPersonajes());
        return "characters/stats";
    }
}
