package daw2.dwes.morty1.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "episodes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Episode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "episode_name", nullable = false, length = 255)
    private String name;

    @Column(name = "air_date")
    private LocalDate airDate;

    @Column(name = "episode_code", length = 20)
    private String episodeCode;

    @ManyToMany(mappedBy = "episodes")
    private Set<Character> characters = new HashSet<>();
}

