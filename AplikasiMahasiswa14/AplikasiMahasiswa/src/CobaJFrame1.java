import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class CobaJFrame1 {

    // Konfigurasi koneksi database sesuai modul (Slide 18)
    private static final String URL = "jdbc:mysql://localhost:3306/db_kampus";
    private static final String USER = "root";
    private static final String PASS = "";

    // Method reusable untuk membuka koneksi ke MySQL
    private static Connection conn() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setSize(410, 350);
        frame.setTitle("Aplikasi Database Mahasiswa");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(245, 247, 250));

        // Judul Header
        JLabel lblJudul = new JLabel("DATA MAHASISWA (CRUD + MySQL)");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblJudul.setForeground(new Color(30, 41, 59));
        lblJudul.setBounds(30, 15, 320, 25);
        frame.add(lblJudul);

        // 1. Label & Input NIM
        JLabel lblNIM = new JLabel("NIM");
        lblNIM.setBounds(30, 50, 100, 25);
        frame.add(lblNIM);

        JTextField txtNIM = new JTextField();
        txtNIM.setBounds(140, 50, 210, 25);
        frame.add(txtNIM);

        // 2. Label & Input Nama
        JLabel lblNama = new JLabel("Nama");
        lblNama.setBounds(30, 85, 100, 25);
        frame.add(lblNama);

        JTextField txtNama = new JTextField();
        txtNama.setBounds(140, 85, 210, 25);
        frame.add(txtNama);

        // 3. Tombol CRUD (Create, Update, Delete)
        JButton btnCreate = new JButton("Create");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");

        btnCreate.setBackground(new Color(22, 163, 74));
        btnCreate.setForeground(Color.WHITE);
        btnUpdate.setBackground(new Color(37, 99, 235));
        btnUpdate.setForeground(Color.WHITE);
        btnDelete.setBackground(new Color(220, 38, 38));
        btnDelete.setForeground(Color.WHITE);

        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        btnCreate.setBounds(30, 130, 100, 30);
        btnUpdate.setBounds(140, 130, 100, 30);
        btnDelete.setBounds(250, 130, 100, 30);

        frame.add(btnCreate);
        frame.add(btnUpdate);
        frame.add(btnDelete);

        // 4. Model Tabel (Read-Only) & JScrollPane
        String[] kolom = {"NIM", "Nama"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 180, 210, 95);
        frame.add(scrollPane);

        // 5. Tombol Edit & View
        JButton btnEdit = new JButton("Edit");
        btnEdit.setBounds(250, 180, 100, 42);
        frame.add(btnEdit);

        JButton btnView = new JButton("View");
        btnView.setBounds(250, 233, 100, 42);
        frame.add(btnView);

        // ==================== EVENT LISTENERS ====================

        // CREATE: Simpan data baru ke tabel mahasiswa di MySQL
        btnCreate.addActionListener(e -> {
            String nim = txtNIM.getText().trim();
            String nama = txtNama.getText().trim();

            if (!validasiInput(frame, nim, nama)) return;

            String sql = "INSERT INTO mahasiswa (nim, nama) VALUES (?, ?)";
            try (Connection c = conn(); PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, nim);
                ps.setString(2, nama);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(frame, "Data berhasil disimpan ke database!");
                loadData(model, frame);
                resetForm(txtNIM, txtNama, btnCreate, btnUpdate, btnDelete, table);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Gagal menyimpan data: " + ex.getMessage());
            }
        });

        // EDIT: Muat data baris terpilih ke kotak input dan kunci NIM
        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Pilih baris pada tabel terlebih dahulu!");
                return;
            }

            txtNIM.setText(model.getValueAt(row, 0).toString());
            txtNama.setText(model.getValueAt(row, 1).toString());

            txtNIM.setEditable(false); // Kunci NIM sebagai Primary Key
            btnCreate.setEnabled(false);
            btnUpdate.setEnabled(true);
            btnDelete.setEnabled(true);
        });

        // UPDATE: Perbarui nama mahasiswa di MySQL berdasarkan NIM
        btnUpdate.addActionListener(e -> {
            String nim = txtNIM.getText().trim();
            String namaBaru = txtNama.getText().trim();

            if (!validasiInput(frame, nim, namaBaru)) return;

            String sql = "UPDATE mahasiswa SET nama = ? WHERE nim = ?";
            try (Connection c = conn(); PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, namaBaru);
                ps.setString(2, nim);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(frame, "Data berhasil diperbarui!");
                loadData(model, frame);
                resetForm(txtNIM, txtNama, btnCreate, btnUpdate, btnDelete, table);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Gagal memperbarui data: " + ex.getMessage());
            }
        });

        // DELETE: Hapus data mahasiswa di MySQL berdasarkan NIM
        btnDelete.addActionListener(e -> {
            String nim = txtNIM.getText().trim();

            int konfirmasi = JOptionPane.showConfirmDialog(
                frame,
                "Yakin ingin menghapus data NIM " + nim + "?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
            );

            if (konfirmasi == JOptionPane.YES_OPTION) {
                String sql = "DELETE FROM mahasiswa WHERE nim = ?";
                try (Connection c = conn(); PreparedStatement ps = c.prepareStatement(sql)) {
                    ps.setString(1, nim);
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(frame, "Data berhasil dihapus!");
                    loadData(model, frame);
                    resetForm(txtNIM, txtNama, btnCreate, btnUpdate, btnDelete, table);
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(frame, "Gagal menghapus data: " + ex.getMessage());
                }
            }
        });

        // VIEW: Tampilkan detail baris yang dipilih dalam pop-up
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
                "Detail Data Mahasiswa",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        // BATAL EDIT: Klik area kosong jendela untuk kembali ke mode Create
        frame.getContentPane().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!txtNIM.isEditable()) {
                    resetForm(txtNIM, txtNama, btnCreate, btnUpdate, btnDelete, table);
                }
            }
        });

        // Muat data awal dari database saat aplikasi pertama kali dibuka
        loadData(model, frame);

        frame.setVisible(true);
    }

    // READ (Data Binding): Mengambil seluruh data dari MySQL ke JTable
    private static void loadData(DefaultTableModel model, JFrame frame) {
        model.setRowCount(0); // Kosongkan tabel sebelum diisi ulang
        String sql = "SELECT nim, nama FROM mahasiswa";

        try (Connection c = conn();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("nim"),
                    rs.getString("nama")
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(frame, "Gagal memuat data database: " + ex.getMessage());
        }
    }

    // Validasi: wajib isi, NIM wajib angka, Nama wajib huruf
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
        if (!nama.matches("[a-zA-Z\\s]+")) {
            JOptionPane.showMessageDialog(frame, "Nama hanya boleh berisi huruf!");
            return false;
        }
        return true;
    }

    // Mengembalikan form dan status tombol ke mode awal (Create)
    private static void resetForm(JTextField txtNIM, JTextField txtNama,
                                  JButton btnCreate, JButton btnUpdate, JButton btnDelete,
                                  JTable table) {
        txtNIM.setText("");
        txtNama.setText("");
        txtNIM.setEditable(true);
        btnCreate.setEnabled(true);
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);
        table.clearSelection();
    }
}