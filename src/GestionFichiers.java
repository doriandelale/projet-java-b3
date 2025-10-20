import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe utilitaire pour gérer la persistance des données
 */
public class GestionFichiers {

    /**
     * Sauvegarde le catalogue dans un fichier
     * @param bibliotheque La bibliothèque à sauvegarder
     * @param nomFichier Nom du fichier de sauvegarde
     * @return true si la sauvegarde a réussi, false sinon
     */
    public static boolean sauvegarderCatalogue(Bibliotheque bibliotheque, String nomFichier) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFichier))) {
            List<Media> catalogue = bibliotheque.getCatalogue();
            oos.writeObject(catalogue);
            return true;
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde du catalogue: " + e.getMessage());
            return false;
        }
    }

    /**
     * Charge le catalogue depuis un fichier
     * @param nomFichier Nom du fichier à charger
     * @param bibliotheque La bibliothèque à remplir
     * @return true si le chargement a réussi, false sinon
     */
    @SuppressWarnings("unchecked")
    public static boolean chargerCatalogue(String nomFichier, Bibliotheque bibliotheque) {
        File fichier = new File(nomFichier);
        if (!fichier.exists()) {
            return false;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomFichier))) {
            List<Media> catalogue = (List<Media>) ois.readObject();
            for (Media media : catalogue) {
                bibliotheque.ajouterMedia(media);
            }
            return true;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erreur lors du chargement du catalogue: " + e.getMessage());
            return false;
        }
    }

    /**
     * Sauvegarde un objet dans un fichier
     * @param objet L'objet à sauvegarder
     * @param nomFichier Nom du fichier de sauvegarde
     * @return true si la sauvegarde a réussi, false sinon
     */
    public static boolean sauvegarderObjet(Object objet, String nomFichier) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFichier))) {
            oos.writeObject(objet);
            return true;
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde de l'objet: " + e.getMessage());
            return false;
        }
    }

    /**
     * Charge un objet depuis un fichier
     * @param nomFichier Nom du fichier à charger
     * @return L'objet chargé ou null en cas d'erreur
     */
    public static Object chargerObjet(String nomFichier) {
        File fichier = new File(nomFichier);
        if (!fichier.exists()) {
            return null;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomFichier))) {
            return ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erreur lors du chargement de l'objet: " + e.getMessage());
            return null;
        }
    }
}
