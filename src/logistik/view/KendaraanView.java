/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logistik.view;

import logistik.controller.KendaraanController;
import logistik.model.Kendaraan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class KendaraanView extends JFrame {

    // ── Color Palette ──
    private static final Color C_NAVY       = new Color(0x0A, 0x19, 0x31);
    private static final Color C_DARK_BLUE  = new Color(0x1A, 0x3D, 0x63);
    private static final Color C_MID_BLUE   = new Color(0x4A, 0x7F, 0xA7);
    private static final Color C_LIGHT_BLUE = new Color(0xB3, 0xCF, 0xE5);
    private static final Color C_OFF_WHITE  = new Color(0xF6, 0xFA, 0xFD);

    private JTable               table;
    private DefaultTableModel    tableModel;
    private JTextField           tfCari;
    private KendaraanController  controller;
    private JFrame               parentFrame;

    public KendaraanView(JFrame parent) {
        this.parentFrame = parent;
        this.controller  = new KendaraanController();
        initComponents();
        loadData(controller.getAll());
    }

    private void initComponents() {
        setTitle("Kelola Data Kendaraan");
        setSize(620, 470);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(C_OFF_WHITE);

        // ── Header ──
        JPanel headerBar = new JPanel(new BorderLayout());
        headerBar.setBackground(C_NAVY);
        headerBar.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        JLabel lblJudul = new JLabel("Tabel Data Kendaraan");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 16));
        lblJudul.setForeground(C_OFF_WHITE);
        headerBar.add(lblJudul, BorderLayout.WEST);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        searchPanel.setBackground(C_NAVY);
        JLabel lblCari = new JLabel("Cari:");
        lblCari.setForeground(C_LIGHT_BLUE);
        tfCari = new JTextField(12);
        tfCari.setBackground(Color.WHITE);
        tfCari.setForeground(C_NAVY);
        tfCari.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_MID_BLUE, 1),
            BorderFactory.createEmptyBorder(3, 6, 3, 6)
        ));
        JButton btnCari = new JButton("Cari Data");
        styleSecondaryButton(btnCari);
        searchPanel.add(lblCari);
        searchPanel.add(tfCari);
        searchPanel.add(btnCari);
        headerBar.add(searchPanel, BorderLayout.EAST);

        // ── Tabel ──
        String[] kolom = {"ID", "Plat Nomor", "Jenis", "Merk"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setBackground(Color.WHITE);
        table.setForeground(C_NAVY);
        table.setGridColor(C_LIGHT_BLUE);
        table.setSelectionBackground(C_DARK_BLUE);
        table.setSelectionForeground(C_OFF_WHITE);
        table.setRowHeight(26);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getColumnModel().getColumn(0).setPreferredWidth(40);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setBackground(C_DARK_BLUE);
        tableHeader.setForeground(C_OFF_WHITE);
        tableHeader.setFont(new Font("Arial", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(C_LIGHT_BLUE, 1));

        // ── Panel bawah ──
        JPanel botPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        botPanel.setBackground(C_OFF_WHITE);
        botPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, C_LIGHT_BLUE));

        JButton btnTambah  = new JButton("Tambah");
        JButton btnEdit    = new JButton("Edit");
        JButton btnHapus   = new JButton("Hapus");
        JButton btnKembali = new JButton("Kembali ke Menu");

        stylePrimaryButton(btnTambah, C_MID_BLUE);
        stylePrimaryButton(btnEdit,   C_DARK_BLUE);
        stylePrimaryButton(btnHapus,  new Color(0xB0, 0x28, 0x28));
        styleSecondaryButton(btnKembali);

        botPanel.add(btnTambah);
        botPanel.add(btnEdit);
        botPanel.add(btnHapus);
        botPanel.add(btnKembali);

        mainPanel.add(headerBar,  BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(botPanel,   BorderLayout.SOUTH);
        add(mainPanel);

        // ── Actions ──
        btnCari.addActionListener(e -> {
            String kw = tfCari.getText().trim();
            loadData(kw.isEmpty() ? controller.getAll() : controller.search(kw));
        });
        tfCari.addActionListener(e -> btnCari.doClick());
        btnTambah.addActionListener(e -> showFormDialog(null));
        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang ingin diedit!"); return; }
            Kendaraan k = new Kendaraan(
                (int)    tableModel.getValueAt(row, 0),
                (String) tableModel.getValueAt(row, 1),
                (String) tableModel.getValueAt(row, 2),
                (String) tableModel.getValueAt(row, 3)
            );
            showFormDialog(k);
        });
        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!"); return; }
            int id = (int) tableModel.getValueAt(row, 0);
            int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Hapus kendaraan ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (konfirmasi == JOptionPane.YES_OPTION) {
                if (controller.delete(id)) {
                    JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
                    loadData(controller.getAll());
                }
            }
        });
        btnKembali.addActionListener(e -> {
            parentFrame.setVisible(true);
            this.dispose();
        });
    }

    private void stylePrimaryButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(C_OFF_WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(7, 14, 7, 14));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void styleSecondaryButton(JButton btn) {
        btn.setBackground(C_LIGHT_BLUE);
        btn.setForeground(C_NAVY);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(7, 14, 7, 14));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void loadData(List<Kendaraan> list) {
        tableModel.setRowCount(0);
        for (Kendaraan k : list) {
            tableModel.addRow(new Object[]{
                k.getId(), k.getPlatNomor(), k.getJenis(), k.getMerk()
            });
        }
    }

    private void showFormDialog(Kendaraan existing) {
        boolean isEdit = (existing != null);
        JDialog dialog = new JDialog(this, isEdit ? "Edit Kendaraan" : "Tambah Kendaraan", true);
        dialog.setSize(340, 260);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel header = new JPanel();
        header.setBackground(C_NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        JLabel lblTitle = new JLabel(isEdit ? "Edit Kendaraan" : "Tambah Kendaraan");
        lblTitle.setForeground(C_OFF_WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 14));
        header.add(lblTitle);
        dialog.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(C_OFF_WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill   = GridBagConstraints.HORIZONTAL;

        JTextField tfPlat  = new JTextField(15);
        styleField(tfPlat);
        String[] jenisOp = {"Truk", "Pickup", "Van"};
        JComboBox<String> cbJenis = new JComboBox<>(jenisOp);
        cbJenis.setBackground(Color.WHITE);
        cbJenis.setForeground(C_NAVY);
        JTextField tfMerk  = new JTextField(15);
        styleField(tfMerk);

        if (isEdit) {
            tfPlat.setText(existing.getPlatNomor());
            cbJenis.setSelectedItem(existing.getJenis());
            tfMerk.setText(existing.getMerk());
        }

        gbc.gridx = 0; gbc.gridy = 0; form.add(styledLabel("Plat Nomor:"), gbc);
        gbc.gridx = 1; form.add(tfPlat, gbc);
        gbc.gridx = 0; gbc.gridy = 1; form.add(styledLabel("Jenis:"), gbc);
        gbc.gridx = 1; form.add(cbJenis, gbc);
        gbc.gridx = 0; gbc.gridy = 2; form.add(styledLabel("Merk:"), gbc);
        gbc.gridx = 1; form.add(tfMerk, gbc);

        JButton btnSimpan = new JButton("Simpan");
        stylePrimaryButton(btnSimpan, C_DARK_BLUE);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        form.add(btnSimpan, gbc);

        dialog.add(form, BorderLayout.CENTER);

        btnSimpan.addActionListener(e -> {
            String plat  = tfPlat.getText().trim();
            String jenis = (String) cbJenis.getSelectedItem();
            String merk  = tfMerk.getText().trim();
            if (plat.isEmpty() || merk.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Semua field wajib diisi!"); return;
            }
            boolean ok;
            if (isEdit) {
                existing.setPlatNomor(plat); existing.setJenis(jenis); existing.setMerk(merk);
                ok = controller.update(existing);
            } else {
                ok = controller.add(new Kendaraan(0, plat, jenis, merk));
            }
            if (ok) {
                JOptionPane.showMessageDialog(dialog, "Data berhasil disimpan.");
                loadData(controller.getAll());
                dialog.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog, "Gagal menyimpan data.");
            }
        });

        dialog.setVisible(true);
    }

    private JLabel styledLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(C_DARK_BLUE);
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        return lbl;
    }

    private void styleField(JTextField tf) {
        tf.setBackground(Color.WHITE);
        tf.setForeground(C_NAVY);
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_MID_BLUE, 1),
            BorderFactory.createEmptyBorder(4, 6, 4, 6)
        ));
    }
}
