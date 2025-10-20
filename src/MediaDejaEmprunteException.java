/**
 * Exception personnalisée levée lorsqu'un utilisateur tente d'emprunter
 * un média qui est déjà emprunté
 */
public class MediaDejaEmprunteException extends Exception {

    /**
     * Constructeur par défaut
     */
    public MediaDejaEmprunteException() {
        super("Ce média est déjà emprunté");
    }

    /**
     * Constructeur avec message personnalisé
     * @param message Le message d'erreur à afficher
     */
    public MediaDejaEmprunteException(String message) {
        super(message);
    }
}
