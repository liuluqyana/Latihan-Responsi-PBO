/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logistik.view;

import javax.swing.*;
import java.awt.*;

public class MenuView extends JFrame {

    // ── Color Palette ──
    private static final Color C_NAVY       = new Color(0x0A, 0x19, 0x31);
    private static final Color C_DARK_BLUE  = new Color(0x1A, 0x3D, 0x63);
    private static final Color C_MID_BLUE   = new Color(0x4A, 0x7F, 0xA7);
    private static final Color C_LIGHT_BLUE = new Color(0xB3, 0xCF, 0xE5);
    private static final Color C_OFF_WHITE  = new Color(0xF6, 0xFA, 0xFD);

    private String username;

    public MenuView(String username) {
        this.username = username;
        initComponents();
    }

    private void initComponents() {
        setTitle("LogistikApp - Menu Utama");
        setSize(380, 320);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(C_OFF_WHITE);

        // ── Header ──
        JPanel headerPanel = new JPanel(new GridBagLayout());
        headerPanel.setBackground(C_NAVY);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        JLabel lblSapa = new JLabel("Selamat Datang, " + username + "!", SwingConstants.CENTER);
        lblSapa.setFont(new Font("Arial", Font.BOLD, 16));
        lblSapa.setForeground(C_OFF_WHITE);
        headerPanel.add(lblSapa);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // ── Content ──
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(C_OFF_WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(16, 30, 16, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.fill   = GridBagConstraints.HORIZONTAL;

        JLabel lblPilih = new JLabel("Pilih menu kelola data:", SwingConstants.CENTER);
        lblPilih.setForeground(C_DARK_BLUE);
        lblPilih.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(lblPilih, gbc);

        JButton btnKendaraan = new JButton("Data Kendaraan");
        btnKendaraan.setBackground(C_MID_BLUE);
        btnKendaraan.setForeground(C_OFF_WHITE);
        btnKendaraan.setFont(new Font("Arial", Font.BOLD, 13));
        btnKendaraan.setFocusPainted(false);
        btnKendaraan.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        btnKendaraan.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        gbc.gridy = 1;
        panel.add(btnKendaraan, gbc);

        JButton btnSopir = new JButton("Data Sopir");
        btnSopir.setBackground(C_DARK_BLUE);
        btnSopir.setForeground(C_OFF_WHITE);
        btnSopir.setFont(new Font("Arial", Font.BOLD, 13));
        btnSopir.setFocusPainted(false);
        btnSopir.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        btnSopir.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        gbc.gridy = 2;
        panel.add(btnSopir, gbc);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBackground(C_LIGHT_BLUE);
        btnLogout.setForeground(C_NAVY);
        btnLogout.setFont(new Font("Arial", Font.BOLD, 13));
        btnLogout.setFocusPainted(false);
        btnLogout.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        btnLogout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        gbc.gridy = 3;
        panel.add(btnLogout, gbc);

        mainPanel.add(panel, BorderLayout.CENTER);
        add(mainPanel);

        btnKendaraan.addActionListener(e -> {
            new KendaraanView(this).setVisible(true);
            this.setVisible(false);
        });

        btnSopir.addActionListener(e -> {
            new SopirView(this).setVisible(true);
            this.setVisible(false);
        });

        btnLogout.addActionListener(e -> {
            int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Yakin ingin logout?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (konfirmasi == JOptionPane.YES_OPTION) {
                new LoginView().setVisible(true);
                this.dispose();
            }
        });
    }
}