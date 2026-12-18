package ma.ens.biblio.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Auteur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String nationalite;

    @OneToMany(mappedBy = "auteur", cascade = CascadeType.ALL)
    @ToString.Exclude
    private List<Livre> livres = new ArrayList<>();
}
