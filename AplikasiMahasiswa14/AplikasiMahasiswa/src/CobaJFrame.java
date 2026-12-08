import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class CobaJFrame {
    
    public static void main(String[] args){

        JFrame frame = new JFrame();
        frame.setSize(400, 300);
        frame.setTitle("Aplikasi Database Java");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

// 1. TOMBOL CRUD
        JButton btnCreate = new JButton("Create");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");

        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        btnCreate.setBounds(30, 120, 100, 30);
        btnUpdate.setBounds(140, 120, 100, 30);
        btnDelete.setBounds(250, 120, 100, 30);

        frame.add(btnCreate);
        frame.add(btnUpdate);
        frame.add(btnDelete);
        
// 2. INPUT DATA
        // label NIM
        JLabel lblNIM = new JLabel("NIM");
        lblNIM.setBounds(30, 30, 100, 30);
        frame.add(lblNIM);

        // input NIM 
        JTextField txtNIM = new JTextField();
        txtNIM.setBounds(140, 30, 200, 30);
        frame.add(txtNIM);

        // label NAMA
        JLabel lblNama = new JLabel("Nama");
        lblNama.setBounds(30, 60, 100, 30);
        frame.add(lblNama);

        // input NAMA
        JTextField txtNama = new JTextField();  
        txtNama.setBounds(140, 60, 200, 30);
        frame.add(txtNama);

// 3. TABEL DATA
        // Membuat Model Tabel
        String[] kolom = {"NIM", "Nama"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Membuat sel tabel tidak dapat diedit langsung
            }
        };

        // Membuat JTable
        JTable table = new JTable(model);
        // Menambahkan JScrollPane untuk JTable
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 170, 210, 75);
        frame.add(scrollPane);
// 4. TOMBOL EDIT DAN VIEW
        JButton btnEdit = new JButton("Edit");
        btnEdit.setBounds(250, 165, 100, 33);
        frame.add(btnEdit);

        JButton btnView = new JButton("View");
        btnView.setBounds(250, 207, 100, 33);
        frame.add(btnView);
        //menyimpan index baris yang diklik
        final int[] selectedRow = {-1};

// 5. EVENT TABEL
        // CREATE: Menampilkan data ke kotak input saat baris tabel diklik
        btnCreate.addActionListener(e -> {
            String nim = txtNIM.getText().trim();
            String nama = txtNama.getText().trim();

            if (!validasiInput(frame, nim, nama)) return;

            // cek agar nim tidak ganda di table 
            for (int i = 0; i < model.getRowCount(); i++){
                if (model.getValueAt(i, 0). toString().equals(nim)) {
                    JOptionPane.showMessageDialog(frame, "NIM sudah ada di tabel!");
                    return;
                }
            }
            model.addRow(new Object[]{nim, nama});
            resetFrom(txtNIM, txtNama, btnCreate, btnUpdate, btnDelete, table);
        });

        // EDIT: Menampilkan data ke kotak input saat baris tabel diklik
        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Pilih baris pada tabel terlebih dahulu!");
                return;
            }

            selectedRow[0] = row;
            txtNIM.setText(model.getValueAt(row, 0).toString());
            txtNama.setText(model.getValueAt(row, 1).toString());

            btnCreate.setEnabled(false);
            btnUpdate.setEnabled(true);
            btnDelete.setEnabled(true);

        });
        // UPDATE: Memperbarui data di JTable saat tombol Update diklik
        btnUpdate.addActionListener(e -> {
            if (selectedRow[0] == -1) return;

            String nim = txtNIM.getText().trim();
            String nama = txtNama.getText().trim();

            if (!validasiInput(frame, nim, nama)) return;

            model.setValueAt(nim, selectedRow[0], 0);
            model.setValueAt(nama, selectedRow[0], 1);

            selectedRow[0] = -1;
            resetFrom(txtNIM, txtNama, btnCreate, btnUpdate, btnDelete, table);
        });
 
        // DELETE: Menghapus data dari JTable saat tombol Delete diklik
        btnDelete.addActionListener(e -> {
            if (selectedRow[0] == -1) return;

            int konfirmasi = JOptionPane.showConfirmDialog(frame, 
            "Apakah Anda yakin ingin menghapus data ini?", 
            "Konfirmasi Hapus", 
            JOptionPane.YES_NO_OPTION);
        
            if (konfirmasi == JOptionPane.YES_OPTION) {
                model.removeRow(selectedRow[0]);
                selectedRow[0] = -1;
                resetFrom(txtNIM, txtNama, btnCreate, btnUpdate, btnDelete, table);
            }
        });

        //VIEW: Menampilkan data dari JTable ke kotak input saat tombol View diklik
        btnView.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Pilih baris pada tabel terlebih dahulu!");
                return;
            }

            String nim = model.getValueAt(row, 0).toString();
            String nama = model.getValueAt(row, 1).toString();

            JOptionPane.showMessageDialog(frame, 
                "NIM: " + nim + "\nNama: " + nama, 
                "Detail Data", 
                JOptionPane.INFORMATION_MESSAGE);
        });

        // BATAL EDIT : klik area kosong di jendela untuk membatalkan edit
        frame.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (selectedRow[0] == -1){
                    selectedRow[0] = -1;
                    resetFrom(txtNIM, txtNama, btnCreate, btnUpdate, btnDelete, table);
                }
            }
        });
        frame.setVisible(true);
    }
    // validasi: wajib diisi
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

    // Mengembalikan form ke kondisi awal
    private static void resetFrom(JTextField txtNIM, JTextField txtNama, JButton btnCreate, JButton btnUpdate, JButton btnDelete, JTable table) {
        
        txtNIM.setText("");
        txtNama.setText("");
        btnCreate.setEnabled(true);
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);
        table.clearSelection();
    }
}
