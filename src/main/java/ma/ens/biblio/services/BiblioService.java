package ma.ens.biblio.services;

import lombok.RequiredArgsConstructor;
import ma.ens.biblio.entities.Auteur;
import ma.ens.biblio.entities.Emprunt;
import ma.ens.biblio.entities.Livre;
import ma.ens.biblio.repositories.AuteurRepository;
import ma.ens.biblio.repositories.EmpruntRepository;
import ma.ens.biblio.repositories.LivreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BiblioService {
    private final AuteurRepository auteurRepo;
    private final LivreRepository livreRepo;
    private final EmpruntRepository empruntRepo;

    public List<Auteur> allAuteurs() { return auteurRepo.findAll(); }
    public Auteur saveAuteur(Auteur a) { return auteurRepo.save(a); }
    public void deleteAuteur(Long id) { auteurRepo.deleteById(id); }

    public List<Livre> filterLivres(String categorie, Long auteurId, Boolean disponible) {
        return livreRepo.filter(categorie, auteurId, disponible);
    }

    public Livre saveLivre(Livre l, Long auteurId) {
        Auteur a = auteurRepo.findById(auteurId).orElseThrow();
        l.setAuteur(a);
        return livreRepo.save(l);
    }

    public void toggleDisponibilite(Long id) {
        Livre l = livreRepo.findById(id).orElseThrow();
        l.setDisponible(!l.isDisponible());
        livreRepo.save(l);
    }

    public void deleteLivre(Long id) { livreRepo.deleteById(id); }

    public List<Emprunt> filterEmprunts(String statut, LocalDate d1, LocalDate d2) {
        return empruntRepo.filter(statut, d1, d2);
    }

    @Transactional
    public Emprunt creerEmprunt(Long livreId, LocalDate dateEmprunt, LocalDate dateRetourPrevue) {
        Livre l = livreRepo.findById(livreId).orElseThrow();
        l.setDisponible(false);
        livreRepo.save(l);
        Emprunt e = new Emprunt(null, dateEmprunt, dateRetourPrevue, null, "EN_COURS", l);
        return empruntRepo.save(e);
    }

    @Transactional
    public Emprunt retournerEmprunt(Long empruntId, LocalDate dateRetourReelle) {
        Emprunt e = empruntRepo.findById(empruntId).orElseThrow();
        e.setDateRetourReelle(dateRetourReelle);
        boolean retard = e.getDateRetourPrevue() != null && dateRetourReelle.isAfter(e.getDateRetourPrevue());
        e.setStatut(retard ? "EN_RETARD" : "RETOURNE");
        Livre l = e.getLivre();
        l.setDisponible(true);
        livreRepo.save(l);
        return empruntRepo.save(e);
    }

    public Map<String, Long> empruntsParMois() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM");
        Map<String, Long> counts = new LinkedHashMap<>();
        for (Emprunt e : empruntRepo.findAll()) {
            if (e.getDateEmprunt() != null) {
                String mois = e.getDateEmprunt().format(fmt);
                counts.merge(mois, 1L, Long::sum);
            }
        }
        return counts;
    }

    public List<Object[]> topAuteurs() { return empruntRepo.topAuteurs(); }

    public double tauxRetard() {
        List<Emprunt> all = empruntRepo.findAll();
        if (all.isEmpty()) return 0.0;
        long retards = all.stream().filter(e -> "EN_RETARD".equals(e.getStatut())).count();
        return Math.round((retards * 10000.0) / all.size()) / 100.0;
    }
}
