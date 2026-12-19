# Mini projet Thymeleaf — Gestion de Bibliothèque (Sujet 1/20)

Application Spring Boot + Thymeleaf + Spring Data JPA (`Auteur`, `Livre`, `Emprunt`) avec CRUD complet, filtrage multi-critères et statistiques (emprunts par mois, auteurs les plus empruntés, taux de retard).

## Lancement
```bash
./mvnw spring-boot:run
```
- Interface Web : `http://localhost:8080/` (`/livres`, `/auteurs`, `/emprunts`)


## Captures d'écran d'exécution

### 1. Tableau de bord Thymeleaf (`/` — statistiques & prêts)
![Tableau de bord Thymeleaf (`/` — statistiques & prêts)](screenshots/01-accueil-dashboard.png)

### 2. Catalogue et gestion des livres (`/livres`)
![Catalogue et gestion des livres (`/livres`)](screenshots/02-catalogue-livres.png)

### 3. Gestion des auteurs (`/auteurs`)
![Gestion des auteurs (`/auteurs`)](screenshots/03-gestion-auteurs.png)

### 4. Suivi des emprunts et retours (`/emprunts`)
![Suivi des emprunts et retours (`/emprunts`)](screenshots/04-suivi-emprunts.png)

### 5. Tests d'intégration Thymeleaf & JPA (`mvnw test`)
![Tests d'intégration Thymeleaf & JPA (`mvnw test`)](screenshots/05-tests-maven.png)
