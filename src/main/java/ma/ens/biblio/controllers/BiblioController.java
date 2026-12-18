package ma.ens.biblio.controllers;

import lombok.RequiredArgsConstructor;
import ma.ens.biblio.entities.Auteur;
import ma.ens.biblio.entities.Livre;
import ma.ens.biblio.services.BiblioService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
public class BiblioController {
    private final BiblioService service;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("totalLivres", service.filterLivres(null, null, null).size());
        model.addAttribute("livresDispo", service.filterLivres(null, null, true).size());
        model.addAttribute("totalEmprunts", service.filterEmprunts(null, null, null).size());
        model.addAttribute("tauxRetard", service.tauxRetard());
        model.addAttribute("empruntsParMois", service.empruntsParMois());
        model.addAttribute("topAuteurs", service.topAuteurs());
        return "index";
    }

    @GetMapping("/livres")
    public String livres(@RequestParam(required = false) String categorie,
                         @RequestParam(required = false) Long auteurId,
                         @RequestParam(required = false) Boolean disponible,
                         Model model) {
        model.addAttribute("livres", service.filterLivres(categorie, auteurId, disponible));
        model.addAttribute("auteurs", service.allAuteurs());
        model.addAttribute("nouveauLivre", new Livre());
        model.addAttribute("categorie", categorie);
        model.addAttribute("auteurId", auteurId);
        model.addAttribute("disponible", disponible);
        return "livres";
    }

    @PostMapping("/livres")
    public String addLivre(@ModelAttribute Livre livre, @RequestParam Long auteurId) {
        service.saveLivre(livre, auteurId);
        return "redirect:/livres";
    }

    @PostMapping("/livres/{id}/toggle")
    public String toggleLivre(@PathVariable Long id) {
        service.toggleDisponibilite(id);
        return "redirect:/livres";
    }

    @PostMapping("/livres/{id}/delete")
    public String deleteLivre(@PathVariable Long id) {
        service.deleteLivre(id);
        return "redirect:/livres";
    }

    @GetMapping("/auteurs")
    public String auteurs(Model model) {
        model.addAttribute("auteurs", service.allAuteurs());
        model.addAttribute("nouvelAuteur", new Auteur());
        return "auteurs";
    }

    @PostMapping("/auteurs")
    public String addAuteur(@ModelAttribute Auteur auteur) {
        service.saveAuteur(auteur);
        return "redirect:/auteurs";
    }

    @PostMapping("/auteurs/{id}/delete")
    public String deleteAuteur(@PathVariable Long id) {
        service.deleteAuteur(id);
        return "redirect:/auteurs";
    }

    @GetMapping("/emprunts")
    public String emprunts(@RequestParam(required = false) String statut,
                           @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate d1,
                           @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate d2,
                           Model model) {
        model.addAttribute("emprunts", service.filterEmprunts(statut, d1, d2));
        model.addAttribute("livresDisponibles", service.filterLivres(null, null, true));
        model.addAttribute("statut", statut);
        model.addAttribute("d1", d1);
        model.addAttribute("d2", d2);
        return "emprunts";
    }

    @PostMapping("/emprunts")
    public String addEmprunt(@RequestParam Long livreId,
                             @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dateEmprunt,
                             @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dateRetourPrevue) {
        service.creerEmprunt(livreId, dateEmprunt, dateRetourPrevue);
        return "redirect:/emprunts";
    }

    @PostMapping("/emprunts/{id}/retour")
    public String returnEmprunt(@PathVariable Long id) {
        service.retournerEmprunt(id, LocalDate.now());
        return "redirect:/emprunts";
    }
}
