package model;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class Revenues extends BaseEntity {

    private YearMonth periode;
    private double montantTotal;
    private List<Facture> factures;

    public Revenues() {
        this.factures = new ArrayList<>();
    }

    public Revenues(YearMonth periode) {
        this.periode = periode;
        this.montantTotal = 0;
        this.factures = new ArrayList<>();
    }

    public YearMonth getPeriode() { return periode; }
    public void setPeriode(YearMonth periode) { this.periode = periode; }

    public double getMontantTotal() { return montantTotal; }

    public List<Facture> getFactures() { return factures; }
    public void setFactures(List<Facture> factures) {
        this.factures = (factures != null) ? new ArrayList<>(factures) : new ArrayList<>();
        recalculerTotal();
    }

    public void addFacture(Facture facture) {
        this.factures.add(facture);
        this.montantTotal += facture.getMontantTotal();
    }

    private void recalculerTotal() {
        this.montantTotal = 0;
        for (Facture f : factures) {
            this.montantTotal += f.getMontantTotal();
        }
    }

    @Override
    public String toString() {
        return "Revenues{" +
                "id=" + id +
                ", periode=" + periode +
                ", montantTotal=" + montantTotal +
                '}';
    }
}