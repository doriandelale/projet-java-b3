import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe représentant une bibliothèque et son catalogue de médias
 */
public class Bibliotheque {
    private List<Media> catalogue = new ArrayList<>();
    private String nom;

    /**
     * Constructeur de la classe Bibliothèque
     * @param nom Nom de la bibliothèque
     */
    public Bibliotheque(String nom) {
        this.nom = nom;
    }   // nom sert a quoi

    /**
     * Ajoute un média au catalogue
     * @param media Le média à ajouter
     */
    public void ajouterMedia(Media media) {
        catalogue.add(media);
    }

    /**
     * Recherche des médias par titre
     * @param motCle Mot-clé à rechercher dans les titres
     * @return Liste des médias correspondants
     */
    public List<Media> rechercherParTitre(String motCle) {
        return catalogue.stream()
                .filter(m -> m.getTitre().toLowerCase().contains(motCle.toLowerCase()))  // m -> m sert a quoi
                .collect(Collectors.toList());
    }

    /**
     * Recherche des médias par année
     * @param annee Année de publication
     * @return Liste des médias correspondants
     */
    public List<Media> rechercherParAnnee(int annee) {
        return catalogue.stream()
                .filter(m -> m.getAnnee() == annee)
                .collect(Collectors.toList());
    }

    /**
     * Recherche des médias disponibles pour emprunt
     * @return Liste des médias disponibles
     */
    public List<Media> rechercherDisponibles() {
        return catalogue.stream()
                .filter(Media::estDisponible)
                .collect(Collectors.toList());
    }

    /**
     * Affiche le catalogue complet
     */
    public void afficherCatalogue() {
        System.out.println("=== CATALOGUE DE LA BIBLIOTHÈQUE " + nom + " ===");
        if (catalogue.isEmpty()) {
            System.out.println("Le catalogue est vide.");
        } else {
            for (int i = 0; i < catalogue.size(); i++) {
                System.out.println((i+1) + ". " + catalogue.get(i).afficherDetails());
            }
        }
    }

    /**
     * Retourne le nombre de médias dans le catalogue
     * @return Nombre de médias
     */
    public int getNombreMedias() {
        return catalogue.size();
    }

    /**
     * Récupère un média par son index dans le catalogue
     * @param index Index du média
     * @return Le média correspondant
     */
    public Media getMedia(int index) {
        if (index >= 0 && index < catalogue.size()) {
            return catalogue.get(index);
        }
        return null;
    }

    /**
     * Retourne la liste complète des médias
     * @return Liste des médias
     */
    public List<Media> getCatalogue() {
        return new ArrayList<>(catalogue);
    }
}
