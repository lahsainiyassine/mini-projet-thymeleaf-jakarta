package ma.ens.biblio.repositories;

import ma.ens.biblio.entities.Livre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LivreRepository extends JpaRepository<Livre, Long> {
    @Query("SELECT l FROM Livre l WHERE (:cat IS NULL OR :cat = '' OR LOWER(l.categorie) LIKE LOWER(CONCAT('%', :cat, '%'))) " +
           "AND (:auteurId IS NULL OR l.auteur.id = :auteurId) " +
           "AND (:dispo IS NULL OR l.disponible = :dispo)")
    List<Livre> filter(@Param("cat") String categorie,
                       @Param("auteurId") Long auteurId,
                       @Param("dispo") Boolean disponible);
}
