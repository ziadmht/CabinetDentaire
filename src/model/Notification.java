package model;
import java.time.LocalDateTime;
public class Notification extends BaseEntity{
    private String message;
    private LocalDateTime dateEnvoi;
    private String type;
    private boolean lu;
    private Utilisateur destinataire;
    public Notification() {}

    public Notification(String message, String type, Utilisateur destinataire) {
        this.message = message;
        this.dateEnvoi = LocalDateTime.now();
        this.type = type;
        this.lu = false;
        this.destinataire = destinataire;
    }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public LocalDateTime getDateEnvoi() { return dateEnvoi; }
    public void setDateEnvoi(LocalDateTime dateEnvoi) { this.dateEnvoi = dateEnvoi; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public boolean isLu() { return lu; }
    public void setLu(boolean lu) { this.lu = lu; }

    public Utilisateur getDestinataire() { return destinataire; }
    public void setDestinataire(Utilisateur destinataire) { this.destinataire = destinataire; }

    @Override
    public String toString() {
        return "Notification{" +
                "id=" + id +
                ", message='" + message + '\'' +
                ", dateEnvoi=" + dateEnvoi +
                ", lu=" + lu +
                '}';
    }
}
