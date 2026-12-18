package ma.ens.biblio.repositories;

import ma.ens.biblio.entities.Emprunt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {
    @Query("SELECT e FROM Emprunt e WHERE (:statut IS NULL OR :statut = '' OR e.statut = :statut) " +
           "AND (:d1 IS NULL OR e.dateEmprunt >= :d1) " +
           "AND (:d2 IS NULL OR e.dateEmprunt <= :d2) ORDER BY e.dateEmprunt DESC")
    List<Emprunt> filter(@Param("statut") String statut,
                         @Param("d1") LocalDate d1,
                         @Param("d2") LocalDate d2);

    @Query("SELECT e.livre.auteur.nom, COUNT(e) FROM Emprunt e GROUP BY e.livre.auteur.nom ORDER BY COUNT(e) DESC")
    List<Object[]> topAuteurs();
}
