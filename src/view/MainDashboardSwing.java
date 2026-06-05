package view;

import controller.*;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class MainDashboardSwing extends JFrame {
    private Utilisateur currentUser;
    private AuthController authController;
    private PatientController patientController;
    private RdvController rdvController;
    private JPanel contentPanel;
    private CardLayout cardLayout;
    
    private JTable patientTable;
    private DefaultTableModel patientModel;
    private DefaultTableModel rdvModel;

    // Couleurs "Professional Flat Design"
    private final Color SIDEBAR_COLOR = new Color(33, 47, 61);
    private final Color HEADER_COLOR = new Color(244, 246, 247);
    private final Color ACCENT_BLUE = new Color(52, 152, 219);
    private final Color SUCCESS_GREEN = new Color(46, 204, 113);
    private final Color TEXT_WHITE = new Color(236, 240, 241);

    public MainDashboardSwing(Utilisateur user, AuthController auth) {
        this.currentUser = user;
        this.authController = auth;
        this.patientController = new PatientController();
        this.rdvController = new RdvController();
        this.cardLayout = new CardLayout();
        this.contentPanel = new JPanel(cardLayout);

        setTitle("CABINET DENTAIRE PRO - " + user.getNom());
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        setupSidebar();
        setupContentPanels();
        
        add(contentPanel, BorderLayout.CENTER);
        
        // Custom Header Bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(HEADER_COLOR);
        topBar.setPreferredSize(new Dimension(0, 60));
        topBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
        
        JLabel logo = new JLabel("  CABINET DENTAIRE MANAGER");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        logo.setForeground(SIDEBAR_COLOR);
        topBar.add(logo, BorderLayout.WEST);
        
        JLabel userInfo = new JLabel("Utilisateur: " + user.getNom() + "  |  Role: " + getRoleLabel() + "    ");
        userInfo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        topBar.add(userInfo, BorderLayout.EAST);
        
        add(topBar, BorderLayout.NORTH);
        
        refreshAll();
    }

    private String getRoleLabel() {
        return currentUser.getRoles().isEmpty() ? "Standard" : currentUser.getRoles().get(0).getNom();
    }

    private void setupSidebar() {
        JPanel sideBar = new JPanel();
        sideBar.setLayout(new BoxLayout(sideBar, BoxLayout.Y_AXIS));
        sideBar.setPreferredSize(new Dimension(230, 0));
        sideBar.setBackground(SIDEBAR_COLOR);
        sideBar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        String[] items = {"Accueil", "Patients", "Rendez-vous", "Deconnexion"};
        for (String item : items) {
            JButton btn = new JButton(item);
            btn.setMaximumSize(new Dimension(210, 45));
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btn.setForeground(TEXT_WHITE);
            btn.setBackground(SIDEBAR_COLOR);
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            btn.addActionListener(e -> {
                if (item.equals("Deconnexion")) {
                    this.dispose();
                    new LoginViewSwing(authController).setVisible(true);
                } else {
                    cardLayout.show(contentPanel, item);
                    refreshAll();
                }
            });
            sideBar.add(btn);
            sideBar.add(Box.createRigidArea(new Dimension(0, 10)));
        }
        add(sideBar, BorderLayout.WEST);
    }

    private void setupContentPanels() {
        // Accueil
        JPanel home = new JPanel(new GridBagLayout());
        home.setBackground(Color.WHITE);
        JLabel welcome = new JLabel("<html><center><h1 style='font-family:Segoe UI; color:#2C3E50'>BIENVENUE DANS VOTRE ESPACE DE GESTION</h1><p style='font-size:14px; color:#7F8C8D'>Gérez vos patients, dossiers médicaux et rendez-vous en toute simplicité.</p></center></html>");
        home.add(welcome);
        contentPanel.add(home, "Accueil");

        // Patients
        contentPanel.add(createPatientPanel(), "Patients");
        // RDV
        contentPanel.add(createRdvPanel(), "Rendez-vous");
    }

    private JPanel createPatientPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String[] cols = {"ID", "NOM", "PRENOM", "TELEPHONE", "MUTUELLE", "N° DOSSIER"};
        patientModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        patientTable = new JTable(patientModel);
        styleTable(patientTable);
        
        p.add(new JScrollPane(patientTable), BorderLayout.CENTER);

        JPanel tools = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        tools.setBackground(Color.WHITE);
        
        JButton addBtn = createStyledButton(" + NOUVEAU PATIENT", ACCENT_BLUE);
        addBtn.addActionListener(e -> {
            PatientDialog diag = new PatientDialog(this);
            diag.setVisible(true);
            if (diag.isSucceeded()) {
                patientController.createPatient(diag.getNom(), diag.getPrenom(), LocalDate.now(), diag.getTel(), diag.getEmail());
                refreshAll();
            }
        });
        
        JButton dossierBtn = createStyledButton(" VOIR DOSSIER MEDICAL ", SUCCESS_GREEN);
        dossierBtn.addActionListener(e -> {
            int row = patientTable.getSelectedRow();
            if (row != -1) {
                int id = (int) patientTable.getValueAt(row, 0);
                Patient pt = patientController.getPatientById(id);
                new DossierViewDialog(this, pt).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélèctionner un patient dans la liste.");
            }
        });

        tools.add(addBtn);
        tools.add(dossierBtn);
        p.add(tools, BorderLayout.NORTH);
        return p;
    }

    private JPanel createRdvPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String[] cols = {"ID", "PATIENT", "DATE & HEURE", "MOTIF", "STATUT"};
        rdvModel = new DefaultTableModel(cols, 0);
        JTable rdvTable = new JTable(rdvModel);
        styleTable(rdvTable);
        p.add(new JScrollPane(rdvTable), BorderLayout.CENTER);

        JPanel tools = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        tools.setBackground(Color.WHITE);
        JButton addBtn = createStyledButton(" PLANIFIER UN RDV ", ACCENT_BLUE);
        addBtn.addActionListener(e -> {
            RdvDialog diag = new RdvDialog(this, patientController.getAllPatients());
            diag.setVisible(true);
            if (diag.isSucceeded()) {
                Rdv r = new Rdv();
                r.setMotif(diag.getMotif());
                r.setDateRdv(diag.getDate());
                r.setStatut("CONFIRME");
                rdvController.createRdv(r);
                refreshAll();
            }
        });
        tools.add(addBtn);
        p.add(tools, BorderLayout.NORTH);
        return p;
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setForeground(Color.WHITE);
        b.setBackground(bg);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void styleTable(JTable table) {
        table.setRowHeight(35);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(235, 245, 251));
        table.setSelectionForeground(Color.BLACK);
        table.setGridColor(new Color(242, 243, 244));
        
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(248, 249, 249));
        header.setForeground(SIDEBAR_COLOR);
        header.setPreferredSize(new Dimension(0, 40));
    }

    private void refreshAll() {
        if (patientModel != null) {
            patientModel.setRowCount(0);
            patientController.getAllPatients().forEach(p -> patientModel.addRow(new Object[]{p.getId(), p.getNom().toUpperCase(), p.getPrenom(), p.getTelephone(), p.getMutuelle(), p.getNumeroDossier()}));
        }
        if (rdvModel != null) {
            rdvModel.setRowCount(0);
            rdvController.getAllRdv().forEach(r -> rdvModel.addRow(new Object[]{r.getId(), "Patient", r.getDateRdv().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")), r.getMotif(), r.getStatut()}));
        }
    }
}
