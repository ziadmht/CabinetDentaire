package model;

import java.time.LocalDateTime;

/**
 * Classe CabinetMedical - Représente le cabinet dentaire lui-même
 */
public class CabinetMedical extends BaseEntity {
    private String nom;
    private String adresse;
    private String telephone;
    private String email;
    private String nombreMedecins;
    private String nombreSecretaires;
    private String horairesOuverture;
    private String horairesJeudi;
    private String horairesVendredi;
    private String horairesJoursFeries;
    private LocalDateTime dateCreation;
    private String numeroLicense;
    private double tauxRendement;

    public CabinetMedical() {
        super();
        this.dateCreation = LocalDateTime.now();
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNombreMedecins() { return nombreMedecins; }
    public void setNombreMedecins(String nombreMedecins) { this.nombreMedecins = nombreMedecins; }

    public String getNombreSecretaires() { return nombreSecretaires; }
    public void setNombreSecretaires(String nombreSecretaires) { this.nombreSecretaires = nombreSecretaires; }

    public String getHorairesOuverture() { return horairesOuverture; }
    public void setHorairesOuverture(String horairesOuverture) { this.horairesOuverture = horairesOuverture; }

    public String getHorairesJeudi() { return horairesJeudi; }
    public void setHorairesJeudi(String horairesJeudi) { this.horairesJeudi = horairesJeudi; }

    public String getHorairesVendredi() { return horairesVendredi; }
    public void setHorairesVendredi(String horairesVendredi) { this.horairesVendredi = horairesVendredi; }

    public String getHorairesJoursFeries() { return horairesJoursFeries; }
    public void setHorairesJoursFeries(String horairesJoursFeries) { this.horairesJoursFeries = horairesJoursFeries; }

    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }

    public String getNumeroLicense() { return numeroLicense; }
    public void setNumeroLicense(String numeroLicense) { this.numeroLicense = numeroLicense; }

    public double getTauxRendement() { return tauxRendement; }
    public void setTauxRendement(double tauxRendement) { this.tauxRendement = tauxRendement; }

    @Override
    public String toString() {
        return "CabinetMedical{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", adresse='" + adresse + '\'' +
                '}';
    }
}
