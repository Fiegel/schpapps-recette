package schpapps.recette.db.ecriture.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * Le modèle des ustensiles.
 */
@Entity
@Table(name = "USTENSILE")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class UstensileModel {

    @Column(name = "USTE_ID")
    @EqualsAndHashCode.Include
    @Id
    private String id;

    @Column(name = "USTE_NOM", nullable = false)
    private String nom;

    public String getId() {
        return id;
    }

    public void setId(final String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(final String nom) {
        this.nom = nom;
    }
}
