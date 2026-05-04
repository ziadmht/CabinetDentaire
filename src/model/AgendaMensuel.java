package model;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
public class AgendaMensuel extends BaseEntity {

    private YearMonth mois;
    private int annee;
    private Medecin medecin;
    private List<Rdv> rdvs;

    public AgendaMensuel() {
        this.rdvs = new ArrayList<>();
    }

    public AgendaMensuel(YearMonth mois, Medecin medecin) {
        this.mois = mois;
        this.annee = mois.getYear();
        this.medecin = medecin;
        this.rdvs = new ArrayList<>();
    }

    public YearMonth getMois() { return mois; }
    public void setMois(YearMonth mois) {
        this.mois = mois;
        this.annee = mois.getYear();
    }

    public int getAnnee() { return annee; }
    public void setAnnee(int annee) { this.annee = annee; }

    public Medecin getMedecin() { return medecin; }
    public void setMedecin(Medecin medecin) { this.medecin = medecin; }

    public List<Rdv> getRdvs() { return rdvs; }
    public void setRdvs(List<Rdv> rdvs) {
        this.rdvs = (rdvs != null) ? new ArrayList<>(rdvs) : new ArrayList<>();
    }

    public void addRdv(Rdv rdv) {
        this.rdvs.add(rdv);
    }

    @Override
    public String toString() {
        return "AgendaMensuel{" +
                "id=" + id +
                ", mois=" + mois +
                ", medecin=" + (medecin != null ? medecin.getNom() : "null") +
                ", nbRdvs=" + rdvs.size() +
                '}';
    }
}