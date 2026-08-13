package schpapps.recette.server.rest.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import schpapps.recette.domain.exception.UstensileExisteDejaException;

import java.util.HashMap;
import java.util.Map;

/**
 * Gestion des réponses en cas d'exceptions.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Gère les erreurs de validation génériques des arguments dans les requêtes des endpoints (fail-fast).
     *
     * @param exception L'exception levée en cas d'au moins un argument invalide.
     * @return La réponse en code 400 avec la liste des arguments invalides.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationExceptions(final MethodArgumentNotValidException exception) {
        final ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Les données fournies sont invalides.");

        final Map<String, String> errorMap = new HashMap<>();
        exception.getBindingResult().getFieldErrors().forEach(error ->
                errorMap.put(error.getField(), error.getDefaultMessage()));

        problemDetail.setTitle("Erreurs de validation");
        problemDetail.setProperty("errors", errorMap);

        return problemDetail;
    }

    /**
     * Gère les erreurs de validation génériques des arguments dans les commandes reçues par le métier.
     *
     * @param exception L'exception levée en cas d'argument illégal.
     * @return La réponse en code 400.
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleDomainException(final IllegalArgumentException exception) {
        final ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, exception.getMessage());

        problemDetail.setTitle("Argument illégal");
        return problemDetail;
    }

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
