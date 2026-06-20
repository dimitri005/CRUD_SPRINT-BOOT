package CDC.CRUD.exception;


// Exception personnalisée, levée quand une personne n'est pas trouvée en base
public class PersonneNotFoundException extends RuntimeException {

    public PersonneNotFoundException(Long id) {
        super("Personne non trouvée avec l'id : " + id);
    }
}