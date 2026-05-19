/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logistik.view;

import logistik.controller.SopirController;
import logistik.model.Sopir;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class SopirView extends JFrame {

    // ── Color Palette ──
    private static final Color C_NAVY       = new Color(0x0A, 0x19, 0x31);
    private static final Color C_DARK_BLUE  = new Color(0x1A, 0x3D, 0x63);
    private static final Color C_MID_BLUE   = new Color(0x4A, 0x7F, 0xA7);
    private static final Color C_LIGHT_BLUE = new Color(0xB3, 0xCF, 0xE5);
    private static final Color C_OFF_WHITE  = new Color(0xF6, 0xFA, 0xFD);

    private JTable            table;
    private DefaultTableModel tableModel;
    private JTextField        tfCari;
    private SopirController   controller;
    private JFrame            parentFrame;

    public SopirView(JFrame parent) {
        this.parentFrame = parent;
        this.controller  = new SopirController();
        initComponents();
        loadData(controller.getAll());
    }

    private void initComponents() {
        setTitle("Kelola Data Sopir");
        setSize(620, 470);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(C_OFF_WHITE);

        // ── Header ──
        JPanel headerBar = new JPanel(new BorderLayout());
        headerBar.setBackground(C_NAVY);
        headerBar.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        JLabel lblJudul = new JLabel("Tabel Data Sopir");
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
        tfCari.setEditable(true);  // FIX: pastikan field bisa diedit
        tfCari.setEnabled(true);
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
        String[] kolom = {"ID", "Nama Sopir", "No SIM", "No HP"};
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
            Sopir s = new Sopir(
                (int)    tableModel.getValueAt(row, 0),
                (String) tableModel.getValueAt(row, 1),
                (String) tableModel.getValueAt(row, 2),
                (String) tableModel.getValueAt(row, 3)
            );
            showFormDialog(s);
        });
        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!"); return; }
            int id = (int) tableModel.getValueAt(row, 0);
            int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Hapus sopir ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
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

    private void loadData(List<Sopir> list) {
        tableModel.setRowCount(0);
        for (Sopir s : list) {
            tableModel.addRow(new Object[]{
                s.getId(), s.getNama(), s.getNoSim(), s.getNoHp()
            });
        }
    }

    private void showFormDialog(Sopir existing) {
        boolean isEdit = (existing != null);

        // FIX: Gunakan JDialog dengan getContentPane() secara eksplisit
        JDialog dialog = new JDialog(this, isEdit ? "Edit Sopir" : "Tambah Sopir", true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setResizable(false);

        Container contentPane = dialog.getContentPane();
        contentPane.setLayout(new BorderLayout());

        // ── Header dialog ──
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(C_NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        JLabel lblTitle = new JLabel(isEdit ? "Edit Sopir" : "Tambah Sopir");
        lblTitle.setForeground(C_OFF_WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 14));
        header.add(lblTitle);
        contentPane.add(header, BorderLayout.NORTH);

        // ── Form ──
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(C_OFF_WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets  = new Insets(8, 8, 8, 8);
        gbc.fill    = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0;

        // FIX: Buat field baru dengan setEditable(true) dan setEnabled(true) eksplisit
        JTextField tfNama  = createEditableField();
        JTextField tfNoSim = createEditableField();
        JTextField tfNoHp  = createEditableField();

        if (isEdit) {
            tfNama.setText(existing.getNama());
            tfNoSim.setText(existing.getNoSim());
            tfNoHp.setText(existing.getNoHp());
        }

        // Label kolom kiri
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        form.add(styledLabel("Nama Sopir :"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        form.add(tfNama, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        form.add(styledLabel("No SIM :"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        form.add(tfNoSim, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        form.add(styledLabel("No HP :"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        form.add(tfNoHp, gbc);

        contentPane.add(form, BorderLayout.CENTER);

        // ── Tombol Simpan ──
        JPanel botPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        botPanel.setBackground(C_OFF_WHITE);
        botPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, C_LIGHT_BLUE));

        JButton btnSimpan = new JButton("Simpan");
        JButton btnBatal  = new JButton("Batal");
        stylePrimaryButton(btnSimpan, C_DARK_BLUE);
        styleSecondaryButton(btnBatal);
        botPanel.add(btnSimpan);
        botPanel.add(btnBatal);

        contentPane.add(botPanel, BorderLayout.SOUTH);

        // FIX: pack() agar ukuran dialog menyesuaikan konten secara otomatis
        dialog.pack();
        dialog.setMinimumSize(new Dimension(380, 260));
        dialog.setLocationRelativeTo(this);

        // ── Actions ──
        btnBatal.addActionListener(e -> dialog.dispose());

        btnSimpan.addActionListener(e -> {
            String nama  = tfNama.getText().trim();
            String noSim = tfNoSim.getText().trim();
            String noHp  = tfNoHp.getText().trim();

            if (nama.isEmpty() || noSim.isEmpty() || noHp.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Semua field wajib diisi!", "Peringatan",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            boolean ok;
            if (isEdit) {
                existing.setNama(nama);
                existing.setNoSim(noSim);
                existing.setNoHp(noHp);
                ok = controller.update(existing);
            } else {
                ok = controller.add(new Sopir(0, nama, noSim, noHp));
            }

            if (ok) {
                JOptionPane.showMessageDialog(dialog, "Data berhasil disimpan.", "Sukses",
                        JOptionPane.INFORMATION_MESSAGE);
                loadData(controller.getAll());
                dialog.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog, "Gagal menyimpan data.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // FIX: Fokus ke field pertama setelah dialog muncul
        dialog.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                tfNama.requestFocusInWindow();
            }
        });

        dialog.setVisible(true);
    }

    /**
     * FIX: Method khusus untuk membuat JTextField yang pasti bisa diedit.
     * Menggantikan styleField() yang tidak mengatur editable/enabled secara eksplisit.
     */
    private JTextField createEditableField() {
        JTextField tf = new JTextField(15);
        tf.setEditable(true);          // pastikan bisa diketik
        tf.setEnabled(true);           // pastikan tidak disabled
        tf.setFocusable(true);         // pastikan bisa menerima fokus keyboard
        tf.setBackground(Color.WHITE);
        tf.setForeground(C_NAVY);
        tf.setFont(new Font("Arial", Font.PLAIN, 13));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_MID_BLUE, 1),
            BorderFactory.createEmptyBorder(4, 6, 4, 6)
        ));
        return tf;
    }

    private JLabel styledLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(C_DARK_BLUE);
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        return lbl;
    }
}