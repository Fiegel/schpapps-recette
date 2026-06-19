package schpapps.recette.db.ecriture.mapper;

import schpapps.recette.db.ecriture.model.UstensileModel;
import schpapps.recette.domain.entite.ustensile.Ustensile;

/**
 * Le mapper entre {@link UstensileModel} et {@link Ustensile}.
 */
public class UstensileMapper {

    /**
     * Convertit un {@link Ustensile} en un {@link UstensileModel}.
     *
     * @param ustensile L'entité du domain à convertir.
     * @return Le modèle équivalent.
     */
    public static UstensileModel toModel(final Ustensile ustensile) {
        if (ustensile == null) {
            return null;
        }

        final UstensileModel ustensileModel = new UstensileModel();
        ustensileModel.setId(ustensile.id);
        ustensileModel.setNom(ustensile.nom);

        return ustensileModel;
    }

    /**
     * Convertit un {@link UstensileModel} en un {@link Ustensile}.
     *
     * @param ustensileModel Le modèle à convertir.
     * @return L'entité du domain équivalente.
     */
    public static Ustensile toDomain(final UstensileModel ustensileModel) {
        if (ustensileModel == null) {
            return null;
        }

        return Ustensile.restaurer(ustensileModel.getId(), ustensileModel.getNom());
    }
}
