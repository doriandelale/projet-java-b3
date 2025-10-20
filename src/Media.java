import java.io.Serializable;

/**
 * Classe abstraite représentant un média dans une bibliothèque
 */
public abstract class Media implements Empruntable,
        Serializable {
    protected String titre;
    protected int annee;
    protected boolean disponible;

    /**
     * Constructeur de la classe Media
     * @param titre Titre du média
     * @param annee Année de publication
     */
    public Media(String titre, int annee) {
        this.titre = titre;
        this.annee = annee;
        this.disponible = true; // Par défaut, un média est disponible
    }

    /**
     * Emprunte le média
     * @throws MediaDejaEmprunteException si le média est déjà emprunté
     */
    @Override
    public void emprunter() throws MediaDejaEmprunteException {
        if (!disponible) {
            throw new MediaDejaEmprunteException("Le média \"" + titre + "\" est déjà emprunté.");
        }
        disponible = false;
    }

    /**
     * Rend le média
     * @throws MediaDejaDisponibleException si le média est déjà disponible
     */
    @Override
    public void rendre() throws MediaDejaDisponibleException {
        if (disponible) {
            throw new MediaDejaDisponibleException("Le média \"" + titre + "\" est déjà disponible.");
        }
        disponible = true;
    }

    /**
     * Vérifie si le média est disponible pour emprunt
     * @return true si le média est disponible, false sinon
     */
    @Override
    public boolean estDisponible() {
        return disponible;
    }

    /**
     * Retourne le titre du média
     * @return Le titre du média
     */
    public String getTitre() {
        return titre;
    }

    /**
     * Retourne l'année de publication du média
     * @return L'année de publication
     */
    public int getAnnee() {
        return annee;
    }

    /**
     * Méthode abstraite pour afficher les détails du média
     * @return Une chaîne décrivant le média
     */
    public abstract String afficherDetails();
}
