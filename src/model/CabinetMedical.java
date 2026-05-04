package model;

import java.util.ArrayList;
import java.util.List;

public class CabinetMedical extends BaseEntity {

    private String nom;
    private String adresse;
    private String telephone;
    private String email;
    private String siret;

    private List<Staff> staffs;
    private List<Patient> patients;
    private List<Revenues> revenues;
    private List<Charges> charges;
    private List<Statistiques> statistiques;

    public CabinetMedical() {
        this.staffs = new ArrayList<>();
        this.patients = new ArrayList<>();
        this.revenues = new ArrayList<>();
        this.charges = new ArrayList<>();
        this.statistiques = new ArrayList<>();
    }

    public CabinetMedical(String nom, String adresse, String telephone, String email) {
        this.nom = nom;
        this.adresse = adresse;
        this.telephone = telephone;
        this.email = email;
        this.staffs = new ArrayList<>();
        this.patients = new ArrayList<>();
        this.revenues = new ArrayList<>();
        this.charges = new ArrayList<>();
        this.statistiques = new ArrayList<>();
    }

    // Getters/Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSiret() { return siret; }
    public void setSiret(String siret) { this.siret = siret; }

    public List<Staff> getStaffs() { return staffs; }
    public void setStaffs(List<Staff> staffs) {
        this.staffs = (staffs != null) ? new ArrayList<>(staffs) : new ArrayList<>();
    }

    public List<Patient> getPatients() { return patients; }
    public void setPatients(List<Patient> patients) {
        this.patients = (patients != null) ? new ArrayList<>(patients) : new ArrayList<>();
    }

    public List<Revenues> getRevenues() { return revenues; }
    public void setRevenues(List<Revenues> revenues) {
        this.revenues = (revenues != null) ? new ArrayList<>(revenues) : new ArrayList<>();
    }

    public List<Charges> getCharges() { return charges; }
    public void setCharges(List<Charges> charges) {
        this.charges = (charges != null) ? new ArrayList<>(charges) : new ArrayList<>();
    }

    public List<Statistiques> getStatistiques() { return statistiques; }
   public void setStatistiques(List<Statistiques> statistiques) {
        this.statistiques=(statistiques !=null)? new ArrayList<>(statistiques) : new ArrayList<>();
   }

    // Méthodes utilitaires
    public void addStaff(Staff staff) { this.staffs.add(staff); }
    public void addPatient(Patient patient) { this.patients.add(patient); }
    public void addRevenues(Revenues revenue) { this.revenues.add(revenue); }
    public void addCharges(Charges charge) { this.charges.add(charge); }
    public void addStatistiques(Statistiques stat) { this.statistiques.add(stat); }

    @Override
    public String toString() {
        return "CabinetMedical{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", adresse='" + adresse + '\'' +
                ", telephone='" + telephone + '\'' +
                ", nbStaff=" + staffs.size() +
                ", nbPatients=" + patients.size() +
                '}';
    }
}