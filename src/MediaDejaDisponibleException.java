/**
 * Exception personnalisée levée lorsqu'un utilisateur tente de rendre
 * un média qui est déjà disponible
 */
public class MediaDejaDisponibleException extends Exception {

    /**
     * Constructeur par défaut
     */
    public MediaDejaDisponibleException() {
        super("Ce média est déjà disponible");
    }

    /**
     * Constructeur avec message personnalisé
     * @param message Le message d'erreur à afficher
     */
    public MediaDejaDisponibleException(String message) {
        super(message);
    }
}
