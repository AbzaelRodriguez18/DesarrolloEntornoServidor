package daw2.dwes.morty1.model.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CharacterDTO {



    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    @NotBlank(message = "El estado es obligatorio")
    private String status;

    @NotBlank(message = "La especie es obligatoria")
    private String species;

    @NotBlank(message = "El tipo es obligatorio")
    private String type;

    @NotBlank(message = "El género es obligatorio")
    @Pattern(regexp = "Male|Female|Genderless|unknown")
    private String gender;

    @NotNull(message = "El peso es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "El peso debe ser mayor que 0")
    @DecimalMax(value = "1000000", inclusive = false,
            message = "El peso debe ser menor que 1000000")
    private Float weight;

    @NotNull(message = "La altura es obligatoria")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "La altura debe ser mayor que 0")
    @DecimalMax(value = "1000000", inclusive = false,
            message = "La altura debe ser menor que 1000000")
    private Float height;

    @NotNull(message = "Debes seleccionar una localización")
    @Positive(message = "La localización debe tener un ID positivo")
    private Long locationId;

    @NotEmpty(message = "El personaje debe pertenecer al menos a un episodio")
    private List<Long> episodeIds;
}


