package model;
import java.time.LocalDateTime;
public abstract class BaseEntity {
    // Attributs (protected = accessible par les classes filles)
    protected int id;
    protected LocalDateTime dateCreation;
    protected LocalDateTime dateDerniereModification;
    protected String creePar;
    protected String modifiePar;
    //constructeur par defaut
    public BaseEntity(){
        this.dateCreation = LocalDateTime.now();
        this.dateDerniereModification = LocalDateTime.now();
    }
    // Constructeur avec paramètres
    public BaseEntity(int id,String creePar){
        this.id = id;
        this.creePar = creePar;
        this.modifiePar = creePar;
        this.dateCreation = LocalDateTime.now();
        this.dateDerniereModification = LocalDateTime.now();
    }
// Getters et Setters
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public LocalDateTime getDateDerniereModification() {
        return dateDerniereModification;
    }

    public void setDateDerniereModification(LocalDateTime dateDerniereModification) {
        this.dateDerniereModification = dateDerniereModification;
    }

    public String getCreePar() {
        return creePar;
    }

    public void setCreePar(String creePar) {
        this.creePar = creePar;
    }

    public String getModifiePar() {
        return modifiePar;
    }

    public void setModifiePar(String modifiePar) {
        this.modifiePar = modifiePar;
    }
    // Méthode utilitaire (met à jour la date et l'utilisateur qui a modifié)
    public void updateModification(String utilisateur){
        this.dateDerniereModification = LocalDateTime.now();
        this.modifiePar=utilisateur;
    }
    @Override //redefinition dune methode heriter
    public String toString() {
        return "BaseEntity{" +
                "id=" + id +
                ", dateCreation=" + dateCreation +
                ", dateDerniereModification=" + dateDerniereModification +
                ", creePar='" + creePar + '\'' +
                ", modifiePar='" + modifiePar + '\'' +
                '}';
    }
}
