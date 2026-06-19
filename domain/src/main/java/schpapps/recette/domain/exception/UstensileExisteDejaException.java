package schpapps.recette.domain.exception;

/**
 * Exception levée lors d'une tentative de création d'un ustensile déjà connu.
 */
public class UstensileExisteDejaException extends RuntimeException {

    /**
     * Constructeur valué.
     *
     * @param message Le message de l'exception.
     */
    public UstensileExisteDejaException(final String message) {
        super(message);
    }

    /**
     * Génère une exception d'ustensile déjà connu en indiquant l'identifiant technique problématique.
     *
     * @param id L'identifiant technique utilisé.
     * @return L'exception.
     */
    public static UstensileExisteDejaException genererById(final String id) {
        return new UstensileExisteDejaException("L'ustensile avec l'identifiant " + id + " existe déjà.");
    }
}
