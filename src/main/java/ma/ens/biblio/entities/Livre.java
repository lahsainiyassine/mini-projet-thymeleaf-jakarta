package ma.ens.biblio.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String isbn;
    private String categorie;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateParution;

    private boolean disponible = true;

    @ManyToOne
    @JoinColumn(name = "auteur_id")
    private Auteur auteur;
}
