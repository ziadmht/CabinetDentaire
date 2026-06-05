package view;

import controller.AuthController;
import model.Utilisateur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Scanner;

public class LoginViewSwing extends JFrame {
    private AuthController authController;
    private JTextField emailField;
    private JPasswordField passwordField;

    public LoginViewSwing(AuthController authController) {
        this.authController = authController;
        setTitle("Cabinet Dentaire - Connexion");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185));
        JLabel titleLabel = new JLabel("AUTHENTIFICATION");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Form
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        formPanel.add(new JLabel("Email :"));
        emailField = new JTextField();
        formPanel.add(emailField);

        formPanel.add(new JLabel("Mot de passe :"));
        passwordField = new JPasswordField();
        formPanel.add(passwordField);

        JButton loginButton = new JButton("Se connecter");
        loginButton.setBackground(new Color(46, 204, 113));
        loginButton.setForeground(Color.WHITE);
        loginButton.addActionListener(this::performLogin);
        
        add(formPanel, BorderLayout.CENTER);
        
        JPanel footerPanel = new JPanel();
        footerPanel.add(loginButton);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private void performLogin(ActionEvent e) {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        Utilisateur user = authController.login(email, password);

        if (user != null) {
            JOptionPane.showMessageDialog(this, "Bienvenue, " + user.getNom());
            this.dispose();
            // Ouvrir le dashboard
            new MainDashboardSwing(user, authController).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Identifiants incorrects !", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
}
