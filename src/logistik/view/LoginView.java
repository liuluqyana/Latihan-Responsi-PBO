/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logistik.view;

import logistik.controller.LoginController;
import logistik.model.User;
import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    // ── Color Palette ──
    private static final Color C_NAVY       = new Color(0x0A, 0x19, 0x31); // #0A1931
    private static final Color C_DARK_BLUE  = new Color(0x1A, 0x3D, 0x63); // #1A3D63
    private static final Color C_MID_BLUE   = new Color(0x4A, 0x7F, 0xA7); // #4A7FA7
    private static final Color C_LIGHT_BLUE = new Color(0xB3, 0xCF, 0xE5); // #B3CFE5
    private static final Color C_OFF_WHITE  = new Color(0xF6, 0xFA, 0xFD); // #F6FAFD

    private JTextField     tfUsername;
    private JPasswordField pfPassword;
    private JButton        btnLogin;
    private LoginController controller;

    public LoginView() {
        controller = new LoginController();
        initComponents();
    }

    private void initComponents() {
        setTitle("LogistikApp - Login");
        setSize(380, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(C_OFF_WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill   = GridBagConstraints.HORIZONTAL;

        // ── Header panel ──
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(C_NAVY);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        JLabel lblJudul = new JLabel("Login Sistem", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 18));
        lblJudul.setForeground(C_OFF_WHITE);
        headerPanel.add(lblJudul);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(headerPanel, gbc);

        // ── Separator ──
        JSeparator sep = new JSeparator();
        sep.setForeground(C_LIGHT_BLUE);
        gbc.gridy = 1;
        panel.add(sep, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel lblUser = new JLabel("Username:");
        lblUser.setForeground(C_DARK_BLUE);
        lblUser.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(lblUser, gbc);

        tfUsername = new JTextField(15);
        tfUsername.setBackground(Color.WHITE);
        tfUsername.setForeground(C_NAVY);
        tfUsername.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_MID_BLUE, 1),
            BorderFactory.createEmptyBorder(4, 6, 4, 6)
        ));
        gbc.gridx = 1;
        panel.add(tfUsername, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        JLabel lblPass = new JLabel("Password:");
        lblPass.setForeground(C_DARK_BLUE);
        lblPass.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(lblPass, gbc);

        pfPassword = new JPasswordField(15);
        pfPassword.setBackground(Color.WHITE);
        pfPassword.setForeground(C_NAVY);
        pfPassword.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_MID_BLUE, 1),
            BorderFactory.createEmptyBorder(4, 6, 4, 6)
        ));
        gbc.gridx = 1;
        panel.add(pfPassword, gbc);

        btnLogin = new JButton("Login");
        btnLogin.setBackground(C_DARK_BLUE);
        btnLogin.setForeground(C_OFF_WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 13));
        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        btnLogin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panel.add(btnLogin, gbc);

        getContentPane().setBackground(C_OFF_WHITE);
        add(panel);

        btnLogin.addActionListener(e -> doLogin());
        pfPassword.addActionListener(e -> doLogin());
    }

    private void doLogin() {
        String username = tfUsername.getText().trim();
        String password = new String(pfPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Username dan password tidak boleh kosong!",
                "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        User user = controller.login(username, password);
        if (user != null) {
            JOptionPane.showMessageDialog(this,
                "Login berhasil! Selamat datang, " + user.getUsername(),
                "Sukses", JOptionPane.INFORMATION_MESSAGE);
            new MenuView(user.getUsername()).setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                "Username atau password salah!",
                "Login Gagal", JOptionPane.ERROR_MESSAGE);
            pfPassword.setText("");
        }
    }
}