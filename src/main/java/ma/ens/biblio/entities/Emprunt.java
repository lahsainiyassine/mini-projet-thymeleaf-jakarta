package ma.ens.biblio.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Emprunt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateEmprunt;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateRetourPrevue;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateRetourReelle;

    private String statut; // EN_COURS, EN_RETARD, RETOURNE

    @ManyToOne
    @JoinColumn(name = "livre_id")
    private Livre livre;
}
