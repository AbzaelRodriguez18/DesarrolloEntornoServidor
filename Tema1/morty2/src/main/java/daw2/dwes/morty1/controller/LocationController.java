
package daw2.dwes.morty1.controller;


import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.model.dto.LocationDTO;
import daw2.dwes.morty1.service.CharacterService;
import daw2.dwes.morty1.service.LocationService;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/locations")
public class LocationController {

    private final LocationService service;
    private final CharacterService characterService;

    public LocationController(
            LocationService service,
            CharacterService characterService) {

        this.service = service;
        this.characterService = characterService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("locations", service.findAll());
        return "locations/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("location", service.findById(id));
        return "locations/detail";
    }

    @GetMapping("/create")
    public String crear(Model model) {

        model.addAttribute("locationDTO", new LocationDTO());
        cargarPersonajes(model);

        return "locations/form";
    }

    @PostMapping("/guardar")
    public String guardar(
            @Valid @ModelAttribute("locationDTO") LocationDTO dto,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            cargarPersonajes(model);
            return "locations/form";
        }

        service.guardarDTO(dto);

        return "redirect:/locations";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Location location = service.findById(id);

        if (location == null) {
            return "redirect:/locations";
        }

        LocationDTO dto = new LocationDTO();

        dto.setId(location.getId());
        dto.setName(location.getName());
        dto.setType(location.getType());
        dto.setDimension(location.getDimension());

        dto.setCharacterIds(
                location.getCharacters().stream()
                        .map(character -> character.getId())
                        .toList()
        );

        model.addAttribute("locationDTO", dto);
        cargarPersonajes(model);

        return "locations/form";
    }

    private void cargarPersonajes(Model model) {
        model.addAttribute("characters", characterService.findAll());
    }

    @GetMapping("/update/{id}")
    public String actualizarUbicacion(@PathVariable Long id) {
        service.actualizarNombreUbicacion(id, "Ubicación actualizada");
        return "redirect:/locations/" + id;
    }

    @GetMapping("/list")
    public String listarUbicaciones(Model modelo) {
        modelo.addAttribute("locations",
                service.obtenerUbicacionesConHumanos());
        return "locations/list";
    }
}
