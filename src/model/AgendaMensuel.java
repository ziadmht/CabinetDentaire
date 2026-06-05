package model;

import java.time.YearMonth;

/**
 * Classe AgendaMensuel - Agenda mensuel du cabinet
 */
public class AgendaMensuel extends BaseEntity {
    private YearMonth mois;
    private int medecinId;
    private String horairesOuverture;
    private String horairesInfermeture;
    private String joursFerier;
    private int capaciteMensuelle;
    private int rdvPreses;

    public AgendaMensuel() {
        super();
        this.mois = YearMonth.now();
    }

    public AgendaMensuel(YearMonth mois, int medecinId) {
        this();
        this.mois = mois;
        this.medecinId = medecinId;
    }

    public YearMonth getMois() { return mois; }
    public void setMois(YearMonth mois) { this.mois = mois; }

    public int getMedecinId() { return medecinId; }
    public void setMedecinId(int medecinId) { this.medecinId = medecinId; }

    public String getHorairesOuverture() { return horairesOuverture; }
    public void setHorairesOuverture(String horairesOuverture) { this.horairesOuverture = horairesOuverture; }

    public String getHorairesInfermeture() { return horairesInfermeture; }
    public void setHorairesInfermeture(String horairesInfermeture) { this.horairesInfermeture = horairesInfermeture; }

    public String getJoursFerier() { return joursFerier; }
    public void setJoursFerier(String joursFerier) { this.joursFerier = joursFerier; }

    public int getCapaciteMensuelle() { return capaciteMensuelle; }
    public void setCapaciteMensuelle(int capaciteMensuelle) { this.capaciteMensuelle = capaciteMensuelle; }

    public int getRdvPreses() { return rdvPreses; }
    public void setRdvPreses(int rdvPreses) { this.rdvPreses = rdvPreses; }

    @Override
    public String toString() {
        return "AgendaMensuel{" +
                "id=" + id +
                ", mois=" + mois +
                ", medecinId=" + medecinId +
                '}';
    }
}
