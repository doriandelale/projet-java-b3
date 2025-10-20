import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Interface utilisateur en mode console pour gérer la bibliothèque
 */
public class InterfaceUtilisateur {
    private Bibliotheque bibliotheque;
    private EmpruntManager empruntManager;
    private Scanner scanner;
    private static final String FICHIER_SAUVEGARDE = "bibliotheque.dat";
    private static final String FICHIER_EMPRUNTS = "emprunts.dat";

    /**
     * Constructeur de l'interface utilisateur
     */
    public InterfaceUtilisateur() {
        scanner = new Scanner(System.in);
        bibliotheque = new Bibliotheque("Municipale");
        empruntManager = new EmpruntManager();

        // Essayer de charger le catalogue existant
        boolean charge = GestionFichiers.chargerCatalogue(FICHIER_SAUVEGARDE, bibliotheque);
        if (charge) {
            System.out.println("Catalogue chargé avec succès.");
        } else {
            System.out.println("Aucun catalogue existant trouvé. Création d'un nouveau catalogue.");
            // Ajouter quelques médias par défaut
            initialiserCatalogue();
        }

        // Charger les emprunts
        Object obj = GestionFichiers.chargerObjet(FICHIER_EMPRUNTS);
        if (obj != null && obj instanceof EmpruntManager) {
            empruntManager = (EmpruntManager) obj;
            System.out.println("Liste des emprunts chargée avec succès.");
        }
    }

    /**
     * Initialise le catalogue avec quelques médias par défaut
     */
    private void initialiserCatalogue() {
        bibliotheque.ajouterMedia(new Livre("Le Petit Prince", 1943, "Antoine de Saint-Exupéry", 96));
        bibliotheque.ajouterMedia(new Livre("1984", 1949, "George Orwell", 328));
        bibliotheque.ajouterMedia(new DVD("Inception", 2010, "Christopher Nolan", 148));
        bibliotheque.ajouterMedia(new DVD("Le Parrain", 1972, "Francis Ford Coppola", 175));
        bibliotheque.ajouterMedia(new CD("Thriller", 1982, "Michael Jackson", 9));
        bibliotheque.ajouterMedia(new CD("Dark Side of the Moon", 1973, "Pink Floyd", 10));
    }

    /**
     * Démarre l'interface utilisateur
     */
    public void demarrer() {
        boolean continuer = true;

        while (continuer) {
            afficherMenu();
            int choix = lireEntier("Votre choix: ");

            switch (choix) {
                case 1:
                    afficherCatalogue();
                    break;
                case 2:
                    rechercherMedia();
                    break;
                case 3:
                    emprunterMedia();
                    break;
                case 4:
                    rendreMedia();
                    break;
                case 5:
                    ajouterNouveauMedia();
                    break;
                case 6:
                    voirMediasEmpruntes();
                    break;
                case 7:
                    GestionFichiers.sauvegarderCatalogue(bibliotheque, FICHIER_SAUVEGARDE);
                    GestionFichiers.sauvegarderObjet(empruntManager, FICHIER_EMPRUNTS);
                    System.out.println("Catalogue et emprunts sauvegardés avec succès.");
                    break;
                case 0:
                    GestionFichiers.sauvegarderCatalogue(bibliotheque, FICHIER_SAUVEGARDE);
                    GestionFichiers.sauvegarderObjet(empruntManager, FICHIER_EMPRUNTS);
                    System.out.println("Merci d'avoir utilisé notre système de bibliothèque. Au revoir !");
                    continuer = false;
                    break;
                default:
                    System.out.println("Option non valide. Veuillez réessayer.");
            }
        }

        scanner.close();
    }

    /**
     * Affiche le menu principal
     */
    private void afficherMenu() {
        System.out.println("\n=== SYSTEME DE GESTION DE BIBLIOTHEQUE BY DODO & RAYOU ===");
        System.out.println("1. Afficher le catalogue");
        System.out.println("2. Rechercher un média");
        System.out.println("3. Emprunter un média");
        System.out.println("4. Rendre un média");
        System.out.println("5. Ajouter un nouveau média");
        System.out.println("6. Voir mes médias empruntés");
        System.out.println("7. Sauvegarder le catalogue");
        System.out.println("0. Quitter");
    }

    /**
     * Affiche le catalogue par catégories
     */
    private void afficherCatalogue() {
        boolean retourMenu = false;

        while (!retourMenu) {
            System.out.println("\n=== CATALOGUE PAR CATEGORIES ===");
            System.out.println("1. Livres");
            System.out.println("2. DVDs");
            System.out.println("3. CDs");
            System.out.println("4. Tout le catalogue");
            System.out.println("5. Retour au menu principal");

            int choix = lireEntier("Votre choix: ");

            switch (choix) {
                case 1:
                    afficherEtEmprunterCategorie("Livre");
                    break;
                case 2:
                    afficherEtEmprunterCategorie("DVD");
                    break;
                case 3:
                    afficherEtEmprunterCategorie("CD");
                    break;
                case 4:
                    bibliotheque.afficherCatalogue();
                    break;
                case 5:
                    retourMenu = true;
                    break;
                default:
                    System.out.println("Option non valide.");
            }
        }
    }

    /**
     * Affiche les médias d'une catégorie spécifique et propose d'en emprunter un
     * @param categorie Le type de média à afficher (Livre, DVD, CD)
     */
    private void afficherEtEmprunterCategorie(String categorie) {
        List<Media> mediasFiltres = new ArrayList<>();
        List<Media> catalogue = bibliotheque.getCatalogue();

        System.out.println("\n=== CATALOGUE DES " + categorie.toUpperCase() + "S ===");

        int index = 1;
        for (Media media : catalogue) {
            if (media.getClass().getSimpleName().equals(categorie)) {
                System.out.println(index + ". " + media.afficherDetails());
                mediasFiltres.add(media);
                index++;
            }
        }

        if (mediasFiltres.isEmpty()) {
            System.out.println("Aucun " + categorie + " dans le catalogue.");
            return;
        }

        System.out.println("\nOptions:");
        System.out.println("1. Emprunter un " + categorie);
        System.out.println("2. Retour aux catégories");

        int choix = lireEntier("Votre choix: ");

        if (choix == 1) {
            int mediaIndex = lireEntier("Entrez le numéro du " + categorie + " à emprunter (0 pour annuler): ") - 1;

            if (mediaIndex == -1) {
                return;
            }

            if (mediaIndex >= 0 && mediaIndex < mediasFiltres.size()) {
                Media media = mediasFiltres.get(mediaIndex);
                try {
                    media.emprunter();
                    empruntManager.ajouterEmprunt(media);
                    System.out.println(categorie + " emprunté avec succès: " + media.getTitre());
                } catch (MediaDejaEmprunteException e) {
                    System.out.println("Erreur: " + e.getMessage());
                }
            } else {
                System.out.println("Numéro de " + categorie + " invalide.");
            }
        }
    }

    /**
     * Recherche un média dans le catalogue
     */
    private void rechercherMedia() {
        System.out.println("\n=== RECHERCHE DE MÉDIAS ===");
        System.out.println("1. Rechercher par titre");
        System.out.println("2. Rechercher par année");
        System.out.println("3. Afficher les médias disponibles");

        int choix = lireEntier("Votre choix: ");
        List<Media> resultats = null;

        switch (choix) {
            case 1:
                String motCle = lireChaine("Entrez un mot-clé du titre: ");
                resultats = bibliotheque.rechercherParTitre(motCle);
                break;
            case 2:
                int annee = lireEntier("Entrez l'année: ");
                resultats = bibliotheque.rechercherParAnnee(annee);
                break;
            case 3:
                resultats = bibliotheque.rechercherDisponibles();
                break;
            default:
                System.out.println("Option non valide.");
                return;
        }

        if (resultats != null && !resultats.isEmpty()) {
            System.out.println("\n=== RÉSULTATS DE LA RECHERCHE ===");
            for (int i = 0; i < resultats.size(); i++) {
                System.out.println((i+1) + ". " + resultats.get(i).afficherDetails());
            }

            // Ajout de l'option pour emprunter directement
            System.out.println("\nVoulez-vous emprunter un des médias trouvés?");
            System.out.println("1. Oui");
            System.out.println("2. Non");

            int emprunter = lireEntier("Votre choix: ");
            if (emprunter == 1) {
                int index = lireEntier("Entrez le numéro du média à emprunter (0 pour annuler): ") - 1;

                if (index == -1) {
                    return;
                }

                if (index >= 0 && index < resultats.size()) {
                    Media media = resultats.get(index);
                    try {
                        media.emprunter();
                        empruntManager.ajouterEmprunt(media);
                        System.out.println("Média emprunté avec succès: " + media.getTitre());
                    } catch (MediaDejaEmprunteException e) {
                        System.out.println("Erreur: " + e.getMessage());
                    }
                } else {
                    System.out.println("Numéro de média invalide.");
                }
            }
        } else {
            System.out.println("Aucun résultat trouvé.");
        }
    }

    /**
     * Emprunte un média du catalogue
     */
    private void emprunterMedia() {
        // Utiliser la nouvelle méthode d'affichage par catégories
        boolean retourMenu = false;

        while (!retourMenu) {
            System.out.println("\n=== EMPRUNTER UN MÉDIA PAR CATÉGORIE ===");
            System.out.println("1. Livres");
            System.out.println("2. DVDs");
            System.out.println("3. CDs");
            System.out.println("4. Tout le catalogue");
            System.out.println("5. Retour au menu principal");

            int choix = lireEntier("Votre choix: ");

            switch (choix) {
                case 1:
                    afficherEtEmprunterCategorie("Livre");
                    break;
                case 2:
                    afficherEtEmprunterCategorie("DVD");
                    break;
                case 3:
                    afficherEtEmprunterCategorie("CD");
                    break;
                case 4:
                    emprunterDeCatalogue();
                    break;
                case 5:
                    retourMenu = true;
                    break;
                default:
                    System.out.println("Option non valide.");
            }
        }
    }

    /**
     * Emprunte un média du catalogue complet
     */
    private void emprunterDeCatalogue() {
        bibliotheque.afficherCatalogue();

        if (bibliotheque.getNombreMedias() == 0) {
            return;
        }

        int index = lireEntier("Entrez le numéro du média à emprunter (0 pour annuler): ") - 1;

        if (index == -1) {
            return;
        }

        Media media = bibliotheque.getMedia(index);
        if (media != null) {
            try {
                media.emprunter();
                empruntManager.ajouterEmprunt(media);
                System.out.println("Média emprunté avec succès: " + media.getTitre());
            } catch (MediaDejaEmprunteException e) {
                System.out.println("Erreur: " + e.getMessage());
            }
        } else {
            System.out.println("Numéro de média invalide.");
        }
    }

    /**
     * Rend un média emprunté
     */
    private void rendreMedia() {
        if (!empruntManager.aMediasEmpruntes()) {
            System.out.println("Vous n'avez aucun média emprunté à rendre.");
            return;
        }

        List<Media> mediasEmpruntes = empruntManager.getMediasEmpruntes();
        System.out.println("\n=== VOS MÉDIAS EMPRUNTÉS ===");
        for (int i = 0; i < mediasEmpruntes.size(); i++) {
            System.out.println((i+1) + ". " + mediasEmpruntes.get(i).afficherDetails());
        }

        int index = lireEntier("Entrez le numéro du média à rendre (0 pour annuler): ") - 1;

        if (index == -1) {
            return;
        }

        if (index >= 0 && index < mediasEmpruntes.size()) {
            Media media = mediasEmpruntes.get(index);
            try {
                media.rendre();
                empruntManager.retirerEmprunt(media);
                System.out.println("Média rendu avec succès: " + media.getTitre());
            } catch (MediaDejaDisponibleException e) {
                System.out.println("Erreur: " + e.getMessage());
            }
        } else {
            System.out.println("Numéro de média invalide.");
        }
    }

    /**
     * Affiche et gère les médias empruntés par l'utilisateur
     */
    private void voirMediasEmpruntes() {
        if (!empruntManager.aMediasEmpruntes()) {
            System.out.println("Vous n'avez aucun média emprunté.");
            System.out.println("Appuyez sur Entrée pour retourner au menu principal...");
            scanner.nextLine();
            return;
        }

        List<Media> mediasEmpruntes = empruntManager.getMediasEmpruntes();
        System.out.println("\n=== VOS MÉDIAS EMPRUNTÉS ===");
        for (int i = 0; i < mediasEmpruntes.size(); i++) {
            System.out.println((i+1) + ". " + mediasEmpruntes.get(i).afficherDetails());
        }

        System.out.println("\nVoulez-vous rendre un média?");
        System.out.println("1. Oui");
        System.out.println("2. Non (retour au menu principal)");

        int choix = lireEntier("Votre choix: ");
        if (choix == 1) {
            int index = lireEntier("Entrez le numéro du média à rendre (0 pour annuler): ") - 1;

            if (index == -1) {
                return;
            }

            if (index >= 0 && index < mediasEmpruntes.size()) {
                Media media = mediasEmpruntes.get(index);
                try {
                    media.rendre();
                    empruntManager.retirerEmprunt(media);
                    System.out.println("Média rendu avec succès: " + media.getTitre());
                } catch (MediaDejaDisponibleException e) {
                    System.out.println("Erreur: " + e.getMessage());
                }
            } else {
                System.out.println("Numéro de média invalide.");
            }
        }
    }

    /**
     * Ajoute un nouveau média au catalogue
     */
    private void ajouterNouveauMedia() {
        System.out.println("\n=== AJOUT D'UN NOUVEAU MÉDIA ===");
        System.out.println("1. Livre");
        System.out.println("2. DVD");
        System.out.println("3. CD");

        int choix = lireEntier("Type de média: ");

        String titre = lireChaine("Titre: ");
        int annee = lireEntier("Année: ");

        Media nouveauMedia = null;

        switch (choix) {
            case 1:
                String auteur = lireChaine("Auteur: ");
                int nbPages = lireEntier("Nombre de pages: ");
                nouveauMedia = new Livre(titre, annee, auteur, nbPages);
                break;
            case 2:
                String realisateur = lireChaine("Réalisateur: ");
                int duree = lireEntier("Durée (minutes): ");
                nouveauMedia = new DVD(titre, annee, realisateur, duree);
                break;
            case 3:
                String artiste = lireChaine("Artiste: ");
                int nbPistes = lireEntier("Nombre de pistes: ");
                nouveauMedia = new CD(titre, annee, artiste, nbPistes);
                break;
            default:
                System.out.println("Type de média non valide.");
                return;
        }

        if (nouveauMedia != null) {
            bibliotheque.ajouterMedia(nouveauMedia);
            System.out.println("Média ajouté avec succès: " + nouveauMedia.getTitre());
        }
    }

    /**
     * Lit une chaîne de caractères depuis l'entrée utilisateur
     * @param message Message à afficher
     * @return La chaîne saisie
     */
    private String lireChaine(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    /**
     * Lit un entier depuis l'entrée utilisateur
     * @param message Message à afficher
     * @return L'entier saisi
     */
    private int lireEntier(String message) {
        while (true) {
            try {
                System.out.print(message);
                int valeur = Integer.parseInt(scanner.nextLine());
                return valeur;
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre valide.");
            }
        }
    }
}
