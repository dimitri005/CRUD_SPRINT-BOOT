package CDC.CRUD;

import jakarta.persistence.*; // Importe toutes les annotations JPA (Entity, Id, GeneratedValue, etc.)

// @Entity : indique à Hibernate/JPA que cette classe représente une table en base de données
@Entity

// @Table(name = "personnes") : précise explicitement le nom de la table en base
// (sans ça, Hibernate utiliserait par défaut le nom de la classe, "Personne")
@Table(name = "personnes")
public class Personne {

    // @Id : marque ce champ comme étant la clé primaire de la table
    @Id

    // @GeneratedValue : indique que la valeur de l'id est générée automatiquement
    // strategy = GenerationType.IDENTITY : délègue la génération à la base de données
    // (auto-incrémentation, comme un AUTO_INCREMENT en SQL)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    // Champs simples, mappés automatiquement vers des colonnes du même nom dans la table
    private String nom;
    private String prenom;
    private String number;

    // ----- Getters et setters -----
    // Nécessaires pour que Spring/Jackson puisse lire et écrire ces champs
    // (notamment pour convertir l'objet en JSON et inversement)

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}