package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.service.CharacterService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/characters")
public class CharacterController {
    private final CharacterService service;

    public CharacterController(CharacterService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("characters", service.findAll());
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

    @GetMapping("/create")
    public String MostrarFormulario(Model model) {
        Character character = new Character();
        character.setLocation(null);
        character.setEpisodes(null);
        model.addAttribute("character", character);
        return "characters/form";
    }

    @PostMapping("/guardar")
    public String GuardarFormulario(@ModelAttribute Character character ) {
        service.Guardar(character);
        return "redirect:/characters";
    }


    @GetMapping("/edit/{id}")
    public String EditarPersonaje(@PathVariable Long id, Model model) {
        model.addAttribute("character", service.findById(id));
        return "characters/form";
    }


    @GetMapping("/list")
    public String listarPersonajes(Model modelo) {
        modelo.addAttribute("characters", service.obtenerPersonajesMasAltosQue(1.70));
        return "characters/list";
    }

    @GetMapping("/stats")
    public String estadisticasPersonajes(Model modelo) {
        modelo.addAttribute("stats", service.obtenerEstadisticasPersonajes());
        return "characters/stats";
    }
}

