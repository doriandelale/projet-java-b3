/**
 * Interface définissant les comportements d'un média empruntable
 */
public interface Empruntable {

    /**
     * Emprunte le média
     * @throws MediaDejaEmprunteException si le média est déjà emprunté
     */
    void emprunter() throws MediaDejaEmprunteException;

    /**
     * Rend le média
     * @throws MediaDejaDisponibleException si le média est déjà disponible
     */
    void rendre() throws MediaDejaDisponibleException;

    /**
     * Vérifie si le média est disponible pour emprunt
     * @return true si le média est disponible, false sinon
     */
    boolean estDisponible();
}




// ce sont les status des media il ce mette a jour comment