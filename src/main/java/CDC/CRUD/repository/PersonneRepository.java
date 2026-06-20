package CDC.CRUD.repository;

import CDC.CRUD.Personne; // Import de l'entité Personne, nécessaire pour le type générique ci-dessous

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// @Repository : indique à Spring que cette interface est un composant
// dédié à l'accès aux données (bonne pratique, même si techniquement
// optionnel quand on étend JpaRepository)
@Repository

// JpaRepository<Personne, Long> :
// - "Personne" : le type de l'entité gérée par ce repository
// - "Long" : le type de la clé primaire (id) de cette entité
//
// En héritant de JpaRepository, cette interface obtient GRATUITEMENT
// (sans écrire une seule ligne de code) toutes les méthodes CRUD de base :
// - findAll()      -> récupérer toutes les personnes
// - findById(id)    -> récupérer une personne par son id
// - save(personne)  -> créer ou mettre à jour une personne
// - deleteById(id)  -> supprimer une personne par son id
// - existsById(id)  -> vérifier si une personne existe
// - count()         -> compter le nombre total de personnes
// ... et bien d'autres
public interface PersonneRepository extends JpaRepository<Personne, Long> {

    // Aucune méthode personnalisée n'est encore ajoutée ici.
    // Si besoin, on pourrait ajouter par exemple :
    // List<Personne> findByNom(String nom);
    // et Spring Data JPA générerait automatiquement la requête SQL correspondante,
    // juste à partir du nom de la méthode.

}