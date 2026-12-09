package frontend;

import backend.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmAnggota extends JFrame {
    private JTextField txtIdAnggota;
    private JTextField txtNama;
    private JTextField txtAlamat;
    private JTextField txtTelepon;
    private JButton btnSimpan;
    private JButton btnTambahBaru;
    private JButton btnHapus;
    private JTextField txtCari;
    private JButton btnCari;
    private JTable tblAnggota;

    public FrmAnggota() {
        initComponents();
        tampilkanData();
        kosongkanForm();
    }

    private void initComponents() {
        setTitle("Form Anggota");
        setSize(470, 425);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblId = new JLabel("ID Anggota");
        lblId.setBounds(20, 20, 100, 25);
        add(lblId);

        txtIdAnggota = new JTextField();
        txtIdAnggota.setBounds(130, 20, 80, 25);
        txtIdAnggota.setEnabled(false);
        add(txtIdAnggota);

        JLabel lblNama = new JLabel("Nama Anggota");
        lblNama.setBounds(20, 55, 100, 25);
        add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(130, 55, 200, 25);
        add(txtNama);

        JLabel lblAlamat = new JLabel("Alamat");
        lblAlamat.setBounds(20, 90, 100, 25);
        add(lblAlamat);

        txtAlamat = new JTextField();
        txtAlamat.setBounds(130, 90, 200, 25);
        add(txtAlamat);

        JLabel lblTelepon = new JLabel("Telepon");
        lblTelepon.setBounds(20, 125, 100, 25);
        add(lblTelepon);

        txtTelepon = new JTextField();
        txtTelepon.setBounds(130, 125, 200, 25);
        add(txtTelepon);

        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(20, 165, 85, 25);
        add(btnSimpan);

        btnTambahBaru = new JButton("Tambah Baru");
        btnTambahBaru.setBounds(20, 200, 115, 25);
        add(btnTambahBaru);

        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(140, 200, 75, 25);
        add(btnHapus);

        txtCari = new JTextField();
        txtCari.setBounds(220, 200, 150, 25);
        add(txtCari);

        btnCari = new JButton("Cari");
        btnCari.setBounds(375, 200, 65, 25);
        add(btnCari);

        tblAnggota = new JTable();
        JScrollPane scrollPane = new JScrollPane(tblAnggota);
        scrollPane.setBounds(20, 235, 420, 135);
        add(scrollPane);

        // Event Listeners
        btnSimpan.addActionListener(evt -> {
            Anggota ang = new Anggota();
            ang.setIdanggota(Integer.parseInt(txtIdAnggota.getText()));
            ang.setNama(txtNama.getText());
            ang.setAlamat(txtAlamat.getText());
            ang.setTelepon(txtTelepon.getText());
            ang.save();
            txtIdAnggota.setText(Integer.toString(ang.getIdanggota()));
            tampilkanData();
        });

        btnHapus.addActionListener(evt -> {
            DefaultTableModel model = (DefaultTableModel) tblAnggota.getModel();
            int row = tblAnggota.getSelectedRow();
            if (row != -1) {
                Anggota ang = new Anggota().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
                ang.delete();
                kosongkanForm();
                tampilkanData();
            }
        });

        btnTambahBaru.addActionListener(evt -> kosongkanForm());

        btnCari.addActionListener(evt -> cari(txtCari.getText()));

        tblAnggota.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                DefaultTableModel model = (DefaultTableModel) tblAnggota.getModel();
                int row = tblAnggota.getSelectedRow();
                txtIdAnggota.setText(model.getValueAt(row, 0).toString());
                txtNama.setText(model.getValueAt(row, 1).toString());
                txtAlamat.setText(model.getValueAt(row, 2).toString());
                txtTelepon.setText(model.getValueAt(row, 3).toString());
            }
        });
    }

    public void kosongkanForm() {
        txtIdAnggota.setText("0");
        txtNama.setText("");
        txtAlamat.setText("");
        txtTelepon.setText("");
    }

    public void tampilkanData() {
        String[] kolom = {"ID", "Nama", "Alamat", "Telepon"};
        ArrayList<Anggota> list = new Anggota().getAll();
        Object[] rowData = new Object[4];

        tblAnggota.setModel(new DefaultTableModel(new Object[][]{}, kolom));

        for (Anggota ang : list) {
            rowData[0] = ang.getIdanggota();
            rowData[1] = ang.getNama();
            rowData[2] = ang.getAlamat();
            rowData[3] = ang.getTelepon();
            ((DefaultTableModel) tblAnggota.getModel()).addRow(rowData);
        }
    }

    public void cari(String keyword) {
        String[] kolom = {"ID", "Nama", "Alamat", "Telepon"};
        ArrayList<Anggota> list = new Anggota().search(keyword);
        Object[] rowData = new Object[4];

        tblAnggota.setModel(new DefaultTableModel(new Object[][]{}, kolom));

        for (Anggota ang : list) {
            rowData[0] = ang.getIdanggota();
            rowData[1] = ang.getNama();
            rowData[2] = ang.getAlamat();
            rowData[3] = ang.getTelepon();
            ((DefaultTableModel) tblAnggota.getModel()).addRow(rowData);
        }
    }

    public static void main(String[] args) {
        new FrmAnggota().setVisible(true);
    }
}