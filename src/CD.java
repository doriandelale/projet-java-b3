/**
 * Classe représentant un CD
 */
public class CD extends Media {

    private String artiste;
    private int nombrePistes;

    /**
     * Constructeur de la classe CD
     * @param titre Titre du CD
     * @param annee Année de publication
     * @param artiste Artiste ou groupe musical
     * @param nombrePistes Nombre de pistes sur le CD
     */
    public CD(String titre, int annee, String artiste, int nombrePistes) {
        super(titre, annee);
        this.artiste = artiste;
        this.nombrePistes = nombrePistes;
    }

    /**
     * Retourne l'artiste ou groupe musical
     * @return L'artiste
     */
    public String getArtiste() {
        return artiste;
    } // si tu recherche l'artiste il te le retourne direct  en param le getartiste est deriere il le recup direct pas besoin de plus

    /**
     * Retourne le nombre de pistes sur le CD
     * @return Le nombre de pistes
     */
    public int getNombrePistes() {
        return nombrePistes;
    }

    /**
     * Affiche les détails du CD
     * @return Une chaîne décrivant le CD
     */
    @Override
    public String afficherDetails() {
        String status = estDisponible() ? "disponible" : "emprunté";
        return "CD: \"" + titre + "\" par " + artiste +
                " (" + annee + "), " + nombrePistes + " pistes, " + status;
    }
}
