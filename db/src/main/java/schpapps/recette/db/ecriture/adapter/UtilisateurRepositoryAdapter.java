package schpapps.recette.db.ecriture.adapter;

import org.springframework.stereotype.Component;
import schpapps.recette.db.ecriture.mapper.UtilisateurMapper;
import schpapps.recette.db.ecriture.model.UtilisateurModel;
import schpapps.recette.db.ecriture.repository.SpringDataUtilisateurRepository;
import schpapps.recette.domain.entite.utilisateur.Utilisateur;
import schpapps.recette.domain.ports.repository.UtilisateurRepository;

import java.util.Optional;

/**
 * L'adaptateur des utilisateurs.
 */
@Component
public class UtilisateurRepositoryAdapter implements UtilisateurRepository {

    private final SpringDataUtilisateurRepository springDataUtilisateurRepository;

    /**
     * Constructeur valué.
     *
     * @param springDataUtilisateurRepository Le repository JPA des utilisateurs.
     */
    public UtilisateurRepositoryAdapter(final SpringDataUtilisateurRepository springDataUtilisateurRepository) {
        this.springDataUtilisateurRepository = springDataUtilisateurRepository;
    }

    @Override
    public Utilisateur save(final Utilisateur utilisateur) {
        final UtilisateurModel utilisateurToSaveModel = UtilisateurMapper.toModel(utilisateur);

        final UtilisateurModel utilisateurSavedModel = springDataUtilisateurRepository.save(utilisateurToSaveModel);

        return UtilisateurMapper.toDomain(utilisateurSavedModel);
    }

    @Override
    public Optional<Utilisateur> getById(final String id) {
        return springDataUtilisateurRepository.findById(id).map(UtilisateurMapper::toDomain);
    }

    @Override
    public boolean existsById(final String id) {
        return springDataUtilisateurRepository.existsById(id);
    }
}
