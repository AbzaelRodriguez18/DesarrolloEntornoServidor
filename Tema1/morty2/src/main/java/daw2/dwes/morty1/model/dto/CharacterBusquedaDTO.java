package daw2.dwes.morty1.model.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CharacterBusquedaDTO {

    private String name;

    private String nameLocation;
}


