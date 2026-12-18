package ma.ens.biblio;

import ma.ens.biblio.entities.Auteur;
import ma.ens.biblio.entities.Livre;
import ma.ens.biblio.services.BiblioService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class BiblioApplication {
    public static void main(String[] args) {
        SpringApplication.run(BiblioApplication.class, args);
    }

    @Bean
    CommandLineRunner seed(BiblioService service) {
        return args -> {
            if (!service.allAuteurs().isEmpty()) return;
            Auteur a1 = service.saveAuteur(new Auteur(null, "Robert C. Martin", "Américaine", null));
            Auteur a2 = service.saveAuteur(new Auteur(null, "Joshua Bloch", "Américaine", null));
            Auteur a3 = service.saveAuteur(new Auteur(null, "Martin Fowler", "Britannique", null));

            Livre l1 = service.saveLivre(new Livre(null, "Clean Code", "978-0132350884", "Architecture", LocalDate.of(2008, 8, 1), true, a1), a1.getId());
            Livre l2 = service.saveLivre(new Livre(null, "Effective Java", "978-0134685991", "Java", LocalDate.of(2018, 1, 6), true, a2), a2.getId());
            Livre l3 = service.saveLivre(new Livre(null, "Refactoring", "978-0134757599", "Architecture", LocalDate.of(2018, 11, 20), true, a3), a3.getId());

            var e1 = service.creerEmprunt(l1.getId(), LocalDate.now().minusDays(20), LocalDate.now().minusDays(5));
            service.retournerEmprunt(e1.getId(), LocalDate.now()); // EN_RETARD
            var e2 = service.creerEmprunt(l2.getId(), LocalDate.now().minusDays(10), LocalDate.now().plusDays(4));
            service.retournerEmprunt(e2.getId(), LocalDate.now().minusDays(2)); // RETOURNE
            service.creerEmprunt(l3.getId(), LocalDate.now(), LocalDate.now().plusDays(14)); // EN_COURS
        };
    }
}
