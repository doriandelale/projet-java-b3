/**
 * Classe représentant un DVD
 */
public class DVD extends Media {

    private String realisateur;
    private int duree; // en minutes

    /**
     * Constructeur de la classe DVD
     * @param titre Titre du DVD
     * @param annee Année de publication
     * @param realisateur Réalisateur du film
     * @param duree Durée du film en minutes
     */
    public DVD(String titre, int annee, String realisateur, int duree) {
        super(titre, annee);
        this.realisateur = realisateur;
        this.duree = duree;
    }

    /**
     * Retourne le réalisateur du film
     * @return Le réalisateur
     */
    public String getRealisateur() {
        return realisateur;
    }

    /**
     * Retourne la durée du film en minutes
     * @return La durée en minutes
     */
    public int getDuree() {
        return duree;
    }

    /**
     * Affiche les détails du DVD
     * @return Une chaîne décrivant le DVD
     */
    @Override
    public String afficherDetails() {
        String status = estDisponible() ? "disponible" : "emprunté";
        return "DVD: \"" + titre + "\" réalisé par " + realisateur +
                " (" + annee + "), " + duree + " minutes, " + status;
    }
}
