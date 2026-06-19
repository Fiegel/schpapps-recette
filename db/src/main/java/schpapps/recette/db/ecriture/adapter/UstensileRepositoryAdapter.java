package schpapps.recette.db.ecriture.adapter;

import org.springframework.stereotype.Component;
import schpapps.recette.db.ecriture.mapper.UstensileMapper;
import schpapps.recette.db.ecriture.model.UstensileModel;
import schpapps.recette.db.ecriture.repository.SpringDataUstensileRepository;
import schpapps.recette.domain.entite.ustensile.Ustensile;
import schpapps.recette.domain.ports.repository.UstensileRepository;

import java.util.Optional;

/**
 * L'adaptateur des ustensiles.
 */
@Component
public class UstensileRepositoryAdapter implements UstensileRepository {

    private final SpringDataUstensileRepository springDataUstensileRepository;

    /**
     * Constructeur valué.
     *
     * @param springDataUstensileRepository Le repository JPA des ustensiles.
     */
    public UstensileRepositoryAdapter(final SpringDataUstensileRepository springDataUstensileRepository) {
        this.springDataUstensileRepository = springDataUstensileRepository;
    }

    @Override
    public Ustensile save(final Ustensile ustensile) {
        final UstensileModel ustensileToSaveModel = UstensileMapper.toModel(ustensile);

        final UstensileModel ustensileSavedModel = springDataUstensileRepository.save(ustensileToSaveModel);

        return UstensileMapper.toDomain(ustensileSavedModel);
    }

    @Override
    public Optional<Ustensile> getById(final String id) {
        return springDataUstensileRepository.findById(id).map(UstensileMapper::toDomain);
    }

    @Override
    public boolean existsById(final String id) {
        return springDataUstensileRepository.existsById(id);
    }
}
