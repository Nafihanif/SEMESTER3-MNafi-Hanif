import java.awt.Color;
import java.awt.Font;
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

public class App {
    // Konfigurasi koneksi database (sesuaikan jika user/password berbeda)
    private static final String URL = "jdbc:mysql://localhost:3306/db_kampus";
    private static final String USER = "root";
    private static final String PASS = "";

    private static DefaultTableModel model;
    private static JTable tabel;
    private static JTextField txtNIM, txtNama;
    private static JButton btnCreate, btnUpdate, btnDelete, btnEdit, btnView, btnReset;
    private static JFrame frame;

    // Method reusable untuk membuka koneksi ke MySQL
    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void main(String[] args) {
        // 1. Setup JFrame (Jendela Utama)
        frame = new JFrame("Aplikasi Database Mahasiswa");
        frame.setSize(450, 420);
        frame.setLocationRelativeTo(null); // Posisi di tengah layar
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); // Mengatur koordinat komponen secara manual
        frame.getContentPane().setBackground(new Color(245, 247, 250));

        // Judul Header
        JLabel lblJudul = new JLabel("MANAJEMEN DATA MAHASISWA");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblJudul.setBounds(30, 15, 300, 25);
        frame.add(lblJudul);

        // 2. Setup JLabel dan JTextField (Form Input)
        JLabel lblNIM = new JLabel("NIM");
        lblNIM.setBounds(30, 55, 80, 25);
        frame.add(lblNIM);

        txtNIM = new JTextField();
        txtNIM.setBounds(120, 55, 285, 28);
        frame.add(txtNIM);

        JLabel lblNama = new JLabel("Nama");
        lblNama.setBounds(30, 95, 80, 25);
        frame.add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(120, 95, 285, 28);
        frame.add(txtNama);

        // 3. Setup JButton (Tombol CRUD)
        btnCreate = new JButton("Create");
        btnCreate.setBounds(30, 140, 85, 30);
        btnCreate.setBackground(new Color(46, 125, 50));
        btnCreate.setForeground(Color.WHITE);
        frame.add(btnCreate);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(125, 140, 85, 30);
        btnUpdate.setEnabled(false); // Nonaktif sebelum menekan Edit
        frame.add(btnUpdate);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(220, 140, 85, 30);
        btnDelete.setEnabled(false); // Nonaktif sebelum menekan Edit
        frame.add(btnDelete);

        btnReset = new JButton("Reset");
        btnReset.setBounds(315, 140, 90, 30);
        frame.add(btnReset);

        // 4. Setup JTable & JScrollPane (Menampilkan Data)
        String[] kolom = {"NIM", "Nama"};
        model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Agar sel tabel tidak bisa diketik langsung
            }
        };

        tabel = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(tabel);
        scrollPane.setBounds(30, 190, 275, 160);
        frame.add(scrollPane);

        btnEdit = new JButton("Edit");
        btnEdit.setBounds(315, 190, 90, 35);
        frame.add(btnEdit);

        btnView = new JButton("View");
        btnView.setBounds(315, 235, 90, 35);
        frame.add(btnView);

        // Muat data awal dari database ke JTable
        loadData();

        // ==================== EVENT LISTENER ====================

        // CREATE: Tambah data ke MySQL
        btnCreate.addActionListener(e -> {
            String nim = txtNIM.getText().trim();
            String nama = txtNama.getText().trim();

            if (!validasiInput(nim, nama)) return;

            String sql = "INSERT INTO mahasiswa (nim, nama) VALUES (?, ?)";
            try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, nim);
                ps.setString(2, nama);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(frame, "Data berhasil ditambahkan!");
                resetForm();
                loadData();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Gagal menambah data: " + ex.getMessage());
            }
        });

        // EDIT: Ambil baris terpilih dari JTable ke JTextField
        btnEdit.addActionListener(e -> {
            int row = tabel.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Pilih baris pada tabel terlebih dahulu!");
                return;
            }

            txtNIM.setText(model.getValueAt(row, 0).toString());
            txtNama.setText(model.getValueAt(row, 1).toString());

            txtNIM.setEditable(false); // NIM sebagai Primary Key dikunci saat edit
            btnCreate.setEnabled(false);
            btnUpdate.setEnabled(true);
            btnDelete.setEnabled(true);
        });

        // UPDATE: Ubah nama mahasiswa di MySQL berdasarkan NIM
        btnUpdate.addActionListener(e -> {
            String nim = txtNIM.getText().trim();
            String namaBaru = txtNama.getText().trim();

            if (!validasiInput(nim, namaBaru)) return;

            String sql = "UPDATE mahasiswa SET nama = ? WHERE nim = ?";
            try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, namaBaru);
                ps.setString(2, nim);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(frame, "Data berhasil diperbarui!");
                resetForm();
                loadData();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Gagal memperbarui data: " + ex.getMessage());
            }
        });

        // DELETE: Hapus data mahasiswa di MySQL
        btnDelete.addActionListener(e -> {
            String nim = txtNIM.getText().trim();
            int konfirmasi = JOptionPane.showConfirmDialog(
                frame, "Yakin ingin menghapus data NIM " + nim + "?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION
            );

            if (konfirmasi == JOptionPane.YES_OPTION) {
                String sql = "DELETE FROM mahasiswa WHERE nim = ?";
                try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
                    ps.setString(1, nim);
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(frame, "Data berhasil dihapus!");
                    resetForm();
                    loadData();
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(frame, "Gagal menghapus data: " + ex.getMessage());
                }
            }
        });

        // VIEW: Tampilkan detail baris yang dipilih lewat pop-up
        btnView.addActionListener(e -> {
            int row = tabel.getSelectedRow();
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

        // RESET: Kembalikan form ke kondisi awal
        btnReset.addActionListener(e -> resetForm());

        frame.setVisible(true);
    }

    // READ: Mengambil semua data dari MySQL dan menampilkannya di JTable
    private static void loadData() {
        model.setRowCount(0); // Bersihkan isi tabel sebelum diisi ulang
        String sql = "SELECT nim, nama FROM mahasiswa";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("nim"),
                    rs.getString("nama")
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(frame, "Koneksi database gagal: " + ex.getMessage());
        }
    }

    // Validasi input kosong & format angka NIM
    private static boolean validasiInput(String nim, String nama) {
        if (nim.isEmpty() || nama.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "NIM dan Nama harus diisi!");
            return false;
        }
        try {
            Long.parseLong(nim); // Menggunakan Long agar aman untuk NIM lebih dari 10 digit
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "NIM harus berupa angka!");
            return false;
        }
        return true;
    }

    // Mengembalikan kondisi input dan status tombol ke mode awal
    private static void resetForm() {
        txtNIM.setText("");
        txtNama.setText("");
        txtNIM.setEditable(true);
        btnCreate.setEnabled(true);
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);
        tabel.clearSelection();
    }
}