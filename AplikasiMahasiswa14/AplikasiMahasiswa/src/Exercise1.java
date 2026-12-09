import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import java.sql.*;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class Exercise1 {

    // ==================== KONFIGURASI DATABASE MYSQL ====================
    private static final String DB_URL  = "jdbc:mysql://localhost:3306/db_kampus";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "";

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }
    public static void main(String[] args) {    
        // ==================== PALET WARNA & FONT ====================
        Color navyPolinema = new Color(15, 41, 74);     // Warna utama header
        Color emasPolinema = new Color(245, 158, 11);   // Warna aksen
        Color bgLatar      = new Color(241, 245, 249);  // Latar belakang kanvas
        Color bgCard       = Color.WHITE;               // Latar kartu (seperti card di web)
        Color borderSoft   = new Color(203, 213, 225);  // Garis tepi halus

        Font fontJudul  = new Font("Segoe UI", Font.BOLD, 16);
        Font fontSub    = new Font("Segoe UI", Font.PLAIN, 12);
        Font fontLabel  = new Font("Segoe UI", Font.BOLD, 12);
        Font fontInput  = new Font("Segoe UI", Font.PLAIN, 13);
        Font fontTombol = new Font("Segoe UI", Font.BOLD, 12);

        // ==================== FRAME UTAMA ====================
        JFrame frame = new JFrame();
        frame.setSize(450, 450);
        frame.setTitle("Aplikasi Database Mahasiswa - POLINEMA");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLayout(null);
        frame.getContentPane().setBackground(bgLatar);

        // ==================== 1. HEADER BANNER & LOGO ====================
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(null);
        headerPanel.setBackground(navyPolinema);
        headerPanel.setBounds(0, 0, 450, 75);
        frame.add(headerPanel);

        // Kotak Logo Polinema (ambil dari src/logo_polinema.png)
        JLabel lblLogo = new JLabel();
        lblLogo.setBounds(25, 13, 48, 48);
        lblLogo.setHorizontalAlignment(SwingConstants.CENTER);

        URL logoUrl = CobaJFrame.class.getResource("/logo_polinema.png");
        if (logoUrl != null) {
            ImageIcon iconAsli = new ImageIcon(logoUrl);
            frame.setIconImage(iconAsli.getImage()); // Mengubah ikon jendela aplikasi
            Image imgHalus = iconAsli.getImage().getScaledInstance(48, 48, Image.SCALE_SMOOTH);
            lblLogo.setIcon(new ImageIcon(imgHalus));
        } else {
            // Tampilan cadangan jika file logo_polinema.png belum ada di folder src
            lblLogo.setText("LOGO");
            lblLogo.setForeground(emasPolinema);
            lblLogo.setFont(fontLabel);
            lblLogo.setBorder(BorderFactory.createLineBorder(emasPolinema));
        }
        headerPanel.add(lblLogo);

        JLabel lblJudul = new JLabel("SISTEM DATA MAHASISWA");
        lblJudul.setFont(fontJudul);
        lblJudul.setForeground(Color.WHITE);
        lblJudul.setBounds(85, 14, 330, 24);
        headerPanel.add(lblJudul);

        JLabel lblSubJudul = new JLabel("Politeknik Negeri Malang • PBO");
        lblSubJudul.setFont(fontSub);
        lblSubJudul.setForeground(emasPolinema);
        lblSubJudul.setBounds(85, 39, 330, 20);
        headerPanel.add(lblSubJudul);

        // Garis aksen emas pemisah header
        JPanel garisAksen = new JPanel();
        garisAksen.setBackground(emasPolinema);
        garisAksen.setBounds(0, 72, 450, 3);
        headerPanel.add(garisAksen);

        // ==================== 2. CARD FORM INPUT & TOMBOL CRUD ====================
        JPanel cardForm = new JPanel();
        cardForm.setLayout(null);
        cardForm.setBackground(bgCard);
        cardForm.setBorder(BorderFactory.createLineBorder(borderSoft, 1));
        cardForm.setBounds(25, 92, 385, 155);
        frame.add(cardForm);

        // Label & Input NIM
        JLabel lblNIM = new JLabel("NIM");
        lblNIM.setFont(fontLabel);
        lblNIM.setForeground(navyPolinema);
        lblNIM.setBounds(18, 16, 75, 28);
        cardForm.add(lblNIM);

        JTextField txtNIM = new JTextField();
        txtNIM.setFont(fontInput);
        txtNIM.setBounds(95, 16, 272, 28);
        txtNIM.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(borderSoft, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8) // Padding dalam input
        ));
        cardForm.add(txtNIM);

        // Label & Input Nama
        JLabel lblNama = new JLabel("Nama");
        lblNama.setFont(fontLabel);
        lblNama.setForeground(navyPolinema);
        lblNama.setBounds(18, 54, 75, 28);
        cardForm.add(lblNama);

        JTextField txtNama = new JTextField();
        txtNama.setFont(fontInput);
        txtNama.setBounds(95, 54, 272, 28);
        txtNama.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(borderSoft, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));
        cardForm.add(txtNama);

        // Tombol CRUD dengan Semantic Color
        JButton btnCreate = new JButton("Create");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");

        desainTombol(btnCreate, new Color(22, 163, 74), Color.WHITE, fontTombol);  // Hijau
        desainTombol(btnUpdate, new Color(37, 99, 235), Color.WHITE, fontTombol);  // Biru
        desainTombol(btnDelete, new Color(220, 38, 38), Color.WHITE, fontTombol);  // Merah

        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        btnCreate.setBounds(18, 102, 110, 34);
        btnUpdate.setBounds(138, 102, 109, 34);
        btnDelete.setBounds(257, 102, 110, 34);

        cardForm.add(btnCreate);
        cardForm.add(btnUpdate);
        cardForm.add(btnDelete);

        // ==================== 3. CARD TABEL DATA & AKSI ====================
        JPanel cardTabel = new JPanel();
        cardTabel.setLayout(null);
        cardTabel.setBackground(bgCard);
        cardTabel.setBorder(BorderFactory.createLineBorder(borderSoft, 1));
        cardTabel.setBounds(25, 262, 385, 132);
        frame.add(cardTabel);

        String[] kolom = {"NIM", "Nama"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setFont(fontInput);
        table.setRowHeight(24);
        table.setGridColor(new Color(226, 232, 240));
        table.setSelectionBackground(new Color(219, 234, 254));
        table.setSelectionForeground(navyPolinema);

        // Styling Header Tabel
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(fontLabel);
        tableHeader.setBackground(navyPolinema);
        tableHeader.setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(18, 16, 248, 100);
        scrollPane.setBorder(BorderFactory.createLineBorder(borderSoft, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        cardTabel.add(scrollPane);

        JButton btnEdit = new JButton("Edit");
        desainTombol(btnEdit, emasPolinema, navyPolinema, fontTombol);
        btnEdit.setBounds(278, 16, 89, 45);
        cardTabel.add(btnEdit);

        JButton btnView = new JButton("View");
        desainTombol(btnView, navyPolinema, Color.WHITE, fontTombol);
        btnView.setBounds(278, 71, 89, 45);
        cardTabel.add(btnView);

        loadData(model, frame);

        // ==================== 4. EVENT HANDLER CRUD ====================
        final int[] selectedRow = {-1};

        // CREATE
        btnCreate.addActionListener(e -> {
            String nim = txtNIM.getText().trim();
            String nama = txtNama.getText().trim();

            if (!validasiInput(frame, nim, nama)) return;

           String sql = "INSERT INTO mahasiswa (nim, nama) VALUES (?, ?)"; // <--- [DIUBAH]
            try (Connection c = getConnection();                            // <--- [DIUBAH]
                 PreparedStatement ps = c.prepareStatement(sql)) {          // <--- [DIUBAH]

                ps.setString(1, nim);                                       // <--- [DIUBAH]
                ps.setString(2, nama);                                      // <--- [DIUBAH]
                ps.executeUpdate();                                         // <--- [DIUBAH]

                JOptionPane.showMessageDialog(frame, "Data berhasil disimpan ke database!");
                loadData(model, frame);                                     // <--- [DIUBAH]
                resetForm(txtNIM, txtNama, btnCreate, btnUpdate, btnDelete, table);

            } catch (SQLException ex) {                                     // <--- [DIUBAH]
                if (ex.getErrorCode() == 1062) {                            // <--- [DIUBAH]
                    JOptionPane.showMessageDialog(frame, "NIM " + nim + " sudah terdaftar di database!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Gagal menyimpan data: " + ex.getMessage());
                }
            }
        });

        // EDIT
        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Pilih baris pada tabel terlebih dahulu!");
                return;
            }

            selectedRow[0] = row;
            txtNIM.setText(model.getValueAt(row, 0).toString());
            txtNama.setText(model.getValueAt(row, 1).toString());

            txtNIM.setEditable(false);                                      // <--- [DITAMBAHKAN] 

            btnCreate.setEnabled(false);
            btnUpdate.setEnabled(true);
            btnDelete.setEnabled(true);
        });

        // UPDATE
        btnUpdate.addActionListener(e -> {
            if (selectedRow[0] == -1) return;

            String nim = txtNIM.getText().trim();
            String nama = txtNama.getText().trim();

            if (!validasiInput(frame, nim, nama)) return;

            String sql = "UPDATE mahasiswa SET nama = ? WHERE nim = ?";     // <--- [DIUBAH]
            try (Connection c = getConnection();                            // <--- [DIUBAH]
                 PreparedStatement ps = c.prepareStatement(sql)) {          // <--- [DIUBAH]

                ps.setString(1, nama);                                      // <--- [DIUBAH]
                ps.setString(2, nim);                                       // <--- [DIUBAH]
                ps.executeUpdate();                                         // <--- [DIUBAH]

                JOptionPane.showMessageDialog(frame, "Data berhasil diperbarui di database!");
                selectedRow[0] = -1;
                loadData(model, frame);                                     // <--- [DIUBAH]
                resetForm(txtNIM, txtNama, btnCreate, btnUpdate, btnDelete, table);

            } catch (SQLException ex) {                                     // <--- [DIUBAH]
                JOptionPane.showMessageDialog(frame, "Gagal memperbarui data: " + ex.getMessage());
            }
        });

        // DELETE
        btnDelete.addActionListener(e -> {
            if (selectedRow[0] == -1) return;

            String nim = txtNIM.getText().trim();                           // <--- [DITAMBAHKAN]
            int konfirmasi = JOptionPane.showConfirmDialog(
                frame,
                "Apakah Anda yakin ingin menghapus data ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
            );

            if (konfirmasi == JOptionPane.YES_OPTION) {
                String sql = "DELETE FROM mahasiswa WHERE nim = ?";         // <--- [DIUBAH]
                try (Connection c = getConnection();                        // <--- [DIUBAH]
                     PreparedStatement ps = c.prepareStatement(sql)) {      // <--- [DIUBAH]

                    ps.setString(1, nim);                                   // <--- [DIUBAH]
                    ps.executeUpdate();                                     // <--- [DIUBAH]

                    JOptionPane.showMessageDialog(frame, "Data berhasil dihapus dari database!");
                    selectedRow[0] = -1;
                    loadData(model, frame);                                 // <--- [DIUBAH]
                    resetForm(txtNIM, txtNama, btnCreate, btnUpdate, btnDelete, table);

                } catch (SQLException ex) {                                 // <--- [DIUBAH]
                    JOptionPane.showMessageDialog(frame, "Gagal menghapus data: " + ex.getMessage());
                }
            }
        });

        // VIEW
        btnView.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Pilih baris pada tabel terlebih dahulu!");
                return;
            }

            String nim = model.getValueAt(row, 0).toString();
            String nama = model.getValueAt(row, 1).toString();

            JOptionPane.showMessageDialog(
                frame,
                "NIM  : " + nim + "\nNama : " + nama,
                "Detail Data",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        // BATAL EDIT (Perbaikan bug: menggunakan != -1)
        MouseAdapter batalEditListener = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (selectedRow[0] != -1) {
                    selectedRow[0] = -1;
                    resetForm(txtNIM, txtNama, btnCreate, btnUpdate, btnDelete, table);
                }
            }
        };
        frame.getContentPane().addMouseListener(batalEditListener);
        cardForm.addMouseListener(batalEditListener);
        cardTabel.addMouseListener(batalEditListener);

        frame.setVisible(true);
    }

    // Method helper untuk styling tombol agar kode tidak berulang (prinsip DRY)

    private static void loadData(DefaultTableModel model, JFrame frame) {          // <--- [BARU]
        model.setRowCount(0);                                                      // <--- [BARU]
        String sql = "SELECT nim, nama FROM mahasiswa";                            // <--- [BARU]

        try (Connection c = getConnection();                                       // <--- [BARU]
             PreparedStatement ps = c.prepareStatement(sql);                     // <--- [BARU]
             ResultSet rs = ps.executeQuery()) {                                   // <--- [BARU]

            while (rs.next()) {                                                    // <--- [BARU]
                model.addRow(new Object[]{                                         // <--- [BARU]
                    rs.getString("nim"),                                           // <--- [BARU]
                    rs.getString("nama")                                           // <--- [BARU]
                });                                                                // <--- [BARU]
            }                                                                      // <--- [BARU]
        } catch (SQLException ex) {                                                // <--- [BARU]
            JOptionPane.showMessageDialog(frame, "Koneksi database gagal: " + ex.getMessage());
        }                                                                          // <--- [BARU]
    }        
                                                                       
    private static void desainTombol(JButton btn, Color bg, Color fg, Font font) {
        btn.setFont(font);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private static boolean validasiInput(JFrame frame, String nim, String nama) {
        if (nim.isEmpty() || nama.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "NIM dan Nama harus diisi!");
            return false;
        }
        try {
            Long.parseLong(nim);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "NIM harus berupa angka!");
            return false;
        }
        if (!nama.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(frame, "Nama hanya boleh mengandung huruf dan spasi!");
            return false;
        }
        return true;
    }

    private static void resetForm(JTextField txtNIM, JTextField txtNama, JButton btnCreate, JButton btnUpdate, JButton btnDelete, JTable table) {
        txtNIM.setText("");
        txtNama.setText("");
        txtNIM.setEditable(true);               // <--- [DITAMBAHKAN] Buka kembali kunci NIM
        txtNIM.setBackground(Color.WHITE);
        btnCreate.setEnabled(true);
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);
        table.clearSelection();
    }
}