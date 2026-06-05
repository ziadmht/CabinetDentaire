package model;

import java.time.LocalDateTime;

/**
 * Classe Notification - Représente une notification système
 */
public class Notification extends BaseEntity {
    private int utilisateurId;
    private String titre;
    private String message;
    private String type; // RDV, FACTURE, CONSULTATION, etc.
    private LocalDateTime dateNotification;
    private boolean lue;
    private String source;

    public Notification() {
        super();
        this.dateNotification = LocalDateTime.now();
        this.lue = false;
    }

    public Notification(int utilisateurId, String titre, String message) {
        this();
        this.utilisateurId = utilisateurId;
        this.titre = titre;
        this.message = message;
    }

    public int getUtilisateurId() { return utilisateurId; }
    public void setUtilisateurId(int utilisateurId) { this.utilisateurId = utilisateurId; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public LocalDateTime getDateNotification() { return dateNotification; }
    public void setDateNotification(LocalDateTime dateNotification) { this.dateNotification = dateNotification; }

    public boolean isLue() { return lue; }
    public void setLue(boolean lue) { this.lue = lue; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    @Override
    public String toString() {
        return "Notification{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", lue=" + lue +
                '}';
    }
}
