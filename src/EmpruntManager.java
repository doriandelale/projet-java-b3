import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe gérant les médias empruntés par l'utilisateur
 */
public class EmpruntManager implements Serializable {
    private List<Media> mediasEmpruntes = new ArrayList<>();  // sa c'est une liste des media emprunter la ou va s oujouter ceux qui le sont ?

    /**
     * Ajoute un média à la liste des emprunts
     * @param media Le média emprunté
     */
    public void ajouterEmprunt(Media media) {
        if (!mediasEmpruntes.contains(media)) {
            mediasEmpruntes.add(media);
        }
    }

    /**
     * Retire un média de la liste des emprunts
     * @param media Le média à retirer
     */
    public void retirerEmprunt(Media media) {
        mediasEmpruntes.remove(media);
    }

    /**
     * Vérifie si l'utilisateur a des médias empruntés
     * @return true si des médias sont empruntés, false sinon
     */
    public boolean aMediasEmpruntes() {
        return !mediasEmpruntes.isEmpty();
    }

    /**
     * Retourne la liste des médias empruntés
     * @return Liste des médias empruntés
     */
    public List<Media> getMediasEmpruntes() {
        return new ArrayList<>(mediasEmpruntes);
    }
}
