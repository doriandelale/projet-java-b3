/**
 * Classe représentant un livre
 */
public class Livre extends Media {

    private String auteur;
    private int nombrePages;

    /**
     * Constructeur de la classe Livre
     * @param titre Titre du livre
     * @param annee Année de publication
     * @param auteur Auteur du livre
     * @param nombrePages Nombre de pages du livre
     */
    public Livre(String titre, int annee, String auteur, int nombrePages) {
        super(titre, annee);
        this.auteur = auteur;
        this.nombrePages = nombrePages;
    }

    /**
     * Retourne l'auteur du livre
     * @return L'auteur du livre
     */
    public String getAuteur() {
        return auteur;
    }

    /**
     * Retourne le nombre de pages du livre
     * @return Le nombre de pages
     */
    public int getNombrePages() {
        return nombrePages;
    }

    /**
     * Affiche les détails du livre
     * @return Une chaîne décrivant le livre
     */
    @Override
    public String afficherDetails() {
        String status = estDisponible() ? "disponible" : "emprunté";
        return "Livre: \"" + titre + "\" par " + auteur +
                " (" + annee + "), " + nombrePages + " pages, " + status;
    }
}
