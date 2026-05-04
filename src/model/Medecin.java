package model;

public class Medecin extends Staff {
    private String specialite;
    private AgendaMensuel agendaMensuel;//crrer a plus tard
    public Medecin(){
        super();
    }
    public Medecin(String nom, String email, String password, String matricule, String telephone, String specialite) {
        super(nom, email, password, matricule, telephone);
        this.specialite = specialite;
    }
    public String getSpecialite() {
        return specialite;
    }
    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public AgendaMensuel getAgendaMensuel() {
        return agendaMensuel;
    }
    public void setAgendaMensuel(AgendaMensuel agendaMensuel){
        this.agendaMensuel=agendaMensuel;
    }
    @Override
    public String toString() {
        return "Medecin{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                ", specialite='" + specialite + '\'' +
                ", matricule='" + matricule + '\'' +
                '}';
    }
}

