package schpapps.recette.server.rest.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import schpapps.recette.domain.exception.UstensileExisteDejaException;

/**
 * Gestion des réponses en cas d'exceptions.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Gère l'excéption levée en cas de tentative de création d'un ustensile déjà connu.
     *
     * @param exception L'exception d'ustensile déjà connu.
     * @return La réponse en code 409.
     */
    @ExceptionHandler(UstensileExisteDejaException.class)
    public ProblemDetail handleUstensileExisteDeja(final UstensileExisteDejaException exception) {
        final ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, exception.getMessage());

        problemDetail.setTitle("Doublon détecté");
        return problemDetail;
    }
}
