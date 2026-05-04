package model;

public class InterventionMedecin extends BaseEntity {

    private Consultation consultation;
    private Acte acte;
    private String notes;
    private int quantite;

    public InterventionMedecin() {}

    public InterventionMedecin(Consultation consultation, Acte acte, int quantite) {
        this.consultation = consultation;
        this.acte = acte;
        this.quantite = quantite;
    }

    public Consultation getConsultation() { return consultation; }
    public void setConsultation(Consultation consultation) { this.consultation = consultation; }

    public Acte getActe() { return acte; }
    public void setActe(Acte acte) { this.acte = acte; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    public double getTotal() {
        return acte != null ? acte.getTarif() * quantite : 0;
    }

    @Override
    public String toString() {
        return "InterventionMedecin{" +
                "id=" + id +
                ", acte=" + (acte != null ? acte.getNom() : "null") +
                ", quantite=" + quantite +
                ", total=" + getTotal() +
                '}';
    }
}