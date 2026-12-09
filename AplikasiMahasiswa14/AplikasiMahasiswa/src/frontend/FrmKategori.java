package frontend;

import backend.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmKategori extends JFrame {
    private JTextField txtIdKategori;
    private JTextField txtNama;
    private JTextField txtKeterangan;
    private JButton btnSimpan;
    private JButton btnTambahBaru;
    private JButton btnHapus;
    private JTextField txtCari;
    private JButton btnCari;
    private JTable tblKategori;

    public FrmKategori() {
        initComponents();
        tampilkanData();
        kosongkanForm();
    }

    private void initComponents() {
        setTitle("Form Kategori");
        setSize(470, 390);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblId = new JLabel("ID Kategori");
        lblId.setBounds(20, 20, 100, 25);
        add(lblId);

        txtIdKategori = new JTextField();
        txtIdKategori.setBounds(130, 20, 80, 25);
        txtIdKategori.setEnabled(false);
        add(txtIdKategori);

        JLabel lblNama = new JLabel("Nama Kategori");
        lblNama.setBounds(20, 55, 100, 25);
        add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(130, 55, 200, 25);
        add(txtNama);

        JLabel lblKet = new JLabel("Keterangan");
        lblKet.setBounds(20, 90, 100, 25);
        add(lblKet);

        txtKeterangan = new JTextField();
        txtKeterangan.setBounds(130, 90, 200, 25);
        add(txtKeterangan);

        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(20, 130, 85, 25);
        add(btnSimpan);

        btnTambahBaru = new JButton("Tambah Baru");
        btnTambahBaru.setBounds(20, 165, 115, 25);
        add(btnTambahBaru);

        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(140, 165, 75, 25);
        add(btnHapus);

        txtCari = new JTextField();
        txtCari.setBounds(220, 165, 150, 25);
        add(txtCari);

        btnCari = new JButton("Cari");
        btnCari.setBounds(375, 165, 65, 25);
        add(btnCari);

        tblKategori = new JTable();
        JScrollPane scrollPane = new JScrollPane(tblKategori);
        scrollPane.setBounds(20, 200, 420, 135);
        add(scrollPane);

        // Event Listeners
        btnSimpan.addActionListener(evt -> {
            Kategori kat = new Kategori();
            kat.setIdkategori(Integer.parseInt(txtIdKategori.getText()));
            kat.setNama(txtNama.getText());
            kat.setKeterangan(txtKeterangan.getText());
            kat.save();
            txtIdKategori.setText(Integer.toString(kat.getIdkategori()));
            tampilkanData();
        });

        btnHapus.addActionListener(evt -> {
            DefaultTableModel model = (DefaultTableModel) tblKategori.getModel();
            int row = tblKategori.getSelectedRow();
            if (row != -1) {
                Kategori kat = new Kategori().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
                kat.delete();
                kosongkanForm();
                tampilkanData();
            }
        });

        btnTambahBaru.addActionListener(evt -> kosongkanForm());

        btnCari.addActionListener(evt -> cari(txtCari.getText()));

        tblKategori.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                DefaultTableModel model = (DefaultTableModel) tblKategori.getModel();
                int row = tblKategori.getSelectedRow();
                txtIdKategori.setText(model.getValueAt(row, 0).toString());
                txtNama.setText(model.getValueAt(row, 1).toString());
                txtKeterangan.setText(model.getValueAt(row, 2).toString());
            }
        });
    }

    public void kosongkanForm() {
        txtIdKategori.setText("0");
        txtNama.setText("");
        txtKeterangan.setText("");
    }

    public void tampilkanData() {
        String[] kolom = {"ID", "Nama", "Keterangan"};
        ArrayList<Kategori> list = new Kategori().getAll();
        Object[] rowData = new Object[3];

        tblKategori.setModel(new DefaultTableModel(new Object[][]{}, kolom));

        for (Kategori kat : list) {
            rowData[0] = kat.getIdkategori();
            rowData[1] = kat.getNama();
            rowData[2] = kat.getKeterangan();
            ((DefaultTableModel) tblKategori.getModel()).addRow(rowData);
        }
    }

    public void cari(String keyword) {
        String[] kolom = {"ID", "Nama", "Keterangan"};
        ArrayList<Kategori> list = new Kategori().search(keyword);
        Object[] rowData = new Object[3];

        tblKategori.setModel(new DefaultTableModel(new Object[][]{}, kolom));

        for (Kategori kat : list) {
            rowData[0] = kat.getIdkategori();
            rowData[1] = kat.getNama();
            rowData[2] = kat.getKeterangan();
            ((DefaultTableModel) tblKategori.getModel()).addRow(rowData);
        }
    }

    public static void main(String[] args) {
        new FrmKategori().setVisible(true);
    }
}