package CDC.CRUD.controller;

import CDC.CRUD.Personne;
import CDC.CRUD.exception.PersonneNotFoundException;
import CDC.CRUD.repository.PersonneRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; // Importe toutes les annotations REST (GetMapping, PostMapping, etc.)

import java.util.List;

// @RestController : indique à Spring que cette classe gère des requêtes HTTP
// et que les réponses des méthodes seront automatiquement converties en JSON
@RestController

// @RequestMapping : préfixe d'URL commun à toutes les routes de ce controller
// Toutes les méthodes ci-dessous sont accessibles via /api/personne/...
@RequestMapping("/api/personne")
public class PersonneController {

    // Le repository est injecté une seule fois via le constructeur (injection de dépendances)
    // "final" garantit qu'il ne peut plus être réassigné après le constructeur
    final PersonneRepository personneRepository;

    // Constructeur utilisé par Spring pour injecter automatiquement
    // une instance de PersonneRepository au démarrage de l'application
    public PersonneController(PersonneRepository personneRepository) {
        this.personneRepository = personneRepository;
    }

    // ----- LECTURE : récupérer toutes les personnes -----
    // Répond aux requêtes GET sur /api/personne
    @GetMapping
    public ResponseEntity<List<Personne>> getAllPersonne() {
        // findAll() est une méthode fournie automatiquement par JpaRepository
        // Elle récupère tous les enregistrements de la table "personnes"
        return new ResponseEntity<>(personneRepository.findAll(), HttpStatus.OK);
    }

    // ----- CRÉATION : ajouter une nouvelle personne -----
    // Répond aux requêtes POST sur /api/personne
    @PostMapping
    public ResponseEntity<Personne> createPersonne(@RequestBody Personne personne) {
        // @RequestBody convertit automatiquement le JSON envoyé en objet Java Personne

        // save() enregistre la nouvelle personne en base et retourne l'objet
        // sauvegardé, avec son id généré automatiquement
        Personne saved = personneRepository.save(personne);

        // Statut 201 (Created) : signale qu'une nouvelle ressource a bien été créée
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // ----- LECTURE : récupérer une personne précise via son id -----
    // {id} est une variable dynamique dans l'URL (ex: /api/personne/3)
    @GetMapping("/{id}")
    public ResponseEntity<Personne> getPersonneById(@PathVariable Long id) {
        // @PathVariable récupère la valeur "{id}" dans l'URL et la convertit en Long

        // findById() retourne un Optional<Personne>
        // .orElseThrow(...) : si la personne n'existe pas, on lève une exception
        // personnalisée au lieu de renvoyer un 404 "silencieux"
        // -> Cette exception sera interceptée par GlobalExceptionHandler,
        //    qui construira automatiquement une réponse JSON détaillée
        Personne personne = personneRepository.findById(id)
                .orElseThrow(() -> new PersonneNotFoundException(id));

        return new ResponseEntity<>(personne, HttpStatus.OK);
    }

    // ----- MISE À JOUR : modifier une personne existante -----
    // Répond aux requêtes PUT sur /api/personne/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Personne> updatePersonne(@PathVariable Long id, @RequestBody Personne details) {
        // On récupère la personne existante, ou on lève une exception si elle n'existe pas
        Personne personne = personneRepository.findById(id)
                .orElseThrow(() -> new PersonneNotFoundException(id));

        // On met à jour ses champs avec les nouvelles valeurs reçues dans le corps
        // de la requête (l'objet "details" envoyé en JSON par le client)
        personne.setNom(details.getNom());
        personne.setPrenom(details.getPrenom());
        personne.setNumber(details.getNumber());

        // On sauvegarde les modifications en base de données
        Personne updated = personneRepository.save(personne);

        // Statut 200 (OK) : la mise à jour s'est déroulée avec succès
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // ----- SUPPRESSION : supprimer une personne -----
    // Répond aux requêtes DELETE sur /api/personne/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePersonne(@PathVariable Long id) {
        // existsById() vérifie si une personne avec cet id existe en base
        // avant de tenter une suppression
        if (!personneRepository.existsById(id)) {
            // Si elle n'existe pas, on lève l'exception personnalisée
            // (interceptée par GlobalExceptionHandler)
            throw new PersonneNotFoundException(id);
        }

        // deleteById() supprime l'enregistrement correspondant en base
        personneRepository.deleteById(id);

        // ResponseEntity<Void> : pas de contenu à renvoyer
        // Statut 204 (No Content) : suppression réussie, rien à afficher
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}