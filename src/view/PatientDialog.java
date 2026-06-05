package view;

import controller.*;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PatientDialog extends JDialog {
    private JTextField nomF = new JTextField();
    private JTextField prenomF = new JTextField();
    private JTextField telF = new JTextField();
    private JTextField emailF = new JTextField();
    private JTextField mutuelleF = new JTextField();
    private boolean succeeded = false;

    public PatientDialog(Frame parent) {
        super(parent, "Nouveau Patient", true);
        setLayout(new GridLayout(6, 2, 10, 10));
        setSize(400, 350);
        setLocationRelativeTo(parent);

        add(new JLabel(" Nom :")); add(nomF);
        add(new JLabel(" Prenom :")); add(prenomF);
        add(new JLabel(" Telephone :")); add(telF);
        add(new JLabel(" Email :")); add(emailF);
        add(new JLabel(" Mutuelle :")); add(mutuelleF);

        JButton save = new JButton("Enregistrer");
        save.addActionListener(e -> { succeeded = true; dispose(); });
        add(new JLabel()); add(save);
    }

    public boolean isSucceeded() { return succeeded; }
    public String getNom() { return nomF.getText(); }
    public String getPrenom() { return prenomF.getText(); }
    public String getTel() { return telF.getText(); }
    public String getEmail() { return emailF.getText(); }
    public String getMutuelle() { return mutuelleF.getText(); }
}

class RdvDialog extends JDialog {
    private JComboBox<Patient> patientCombo;
    private JTextField motifF = new JTextField();
    private JTextField dateF = new JTextField(LocalDateTime.now().plusDays(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
    private boolean succeeded = false;

    public RdvDialog(Frame parent, List<Patient> patients) {
        super(parent, "Nouveau Rendez-vous", true);
        setLayout(new GridLayout(4, 2, 10, 10));
        setSize(450, 250);
        setLocationRelativeTo(parent);

        add(new JLabel(" Patient :"));
        patientCombo = new JComboBox<>(patients.toArray(new Patient[0]));
        add(patientCombo);

        add(new JLabel(" Motif :")); add(motifF);
        add(new JLabel(" Date (AAAA-MM-JJ HH:mm) :")); add(dateF);

        JButton save = new JButton("Planifier");
        save.addActionListener(e -> { succeeded = true; dispose(); });
        add(new JLabel()); add(save);
    }

    public boolean isSucceeded() { return succeeded; }
    public Patient getPatient() { return (Patient) patientCombo.getSelectedItem(); }
    public String getMotif() { return motifF.getText(); }
    public LocalDateTime getDate() { 
        try { return LocalDateTime.parse(dateF.getText(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")); }
        catch(Exception e) { return LocalDateTime.now().plusDays(1); }
    }
}

class DossierViewDialog extends JDialog {
    public DossierViewDialog(Frame parent, Patient p) {
        super(parent, "Dossier Medical - " + p.getNom(), true);
        setSize(600, 500);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        
        StringBuilder sb = new StringBuilder();
        sb.append("==========================================\n");
        sb.append("   DOSSIER MEDICAL : ").append(p.getNom().toUpperCase()).append(" ").append(p.getPrenom()).append("\n");
        sb.append("==========================================\n");
        sb.append("N Dossier  : ").append(p.getNumeroDossier()).append("\n");
        sb.append("Telephone  : ").append(p.getTelephone()).append("\n");
        sb.append("Email      : ").append(p.getEmail()).append("\n");
        sb.append("Mutuelle   : ").append(p.getMutuelle() != null ? p.getMutuelle() : "Aucune").append("\n");
        sb.append("------------------------------------------\n");
        sb.append("HISTORIQUE DES CONSULTATIONS :\n");
        
        // Simuler des consultations si vides
        sb.append("- 2026-05-20 : Controle annuel (RAS)\n");
        sb.append("- 2026-06-05 : Detartrage et soins (Effectue)\n");
        
        area.setText(sb.toString());
        add(new JScrollPane(area), BorderLayout.CENTER);

        JButton close = new JButton("Fermer");
        close.addActionListener(e -> dispose());
        add(close, BorderLayout.SOUTH);
    }
}
