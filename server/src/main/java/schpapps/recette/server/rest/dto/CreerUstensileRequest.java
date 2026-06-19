package schpapps.recette.server.rest.dto;

/**
 * DTO de la requête de création d'un ustensile.
 *
 * @param nom Le nom de l'ustensile à créer.
 */
public record CreerUstensileRequest(String nom) {
}
