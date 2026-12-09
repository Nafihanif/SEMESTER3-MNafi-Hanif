package frontend;

import backend.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmPeminjaman extends JFrame {
    private JTextField txtIdPeminjaman;
    private JTextField txtIdAnggota;
    private JButton btnCariAnggota;
    private JLabel lblNamaAnggota;
    private JTextField txtIdBuku;
    private JButton btnCariBuku;
    private JLabel lblJudulBuku;
    private JTextField txtTanggalPinjam;
    private JTextField txtTanggalKembali;
    private JButton btnSimpan;
    private JButton btnTambahBaru;
    private JButton btnHapus;
    private JTable tblPeminjaman;

    public FrmPeminjaman() {
        initComponents();
        tampilkanData();
        kosongkanForm();
    }

    private void initComponents() {
        setTitle("Form Peminjaman");
        setSize(520, 465);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblId = new JLabel("ID");
        lblId.setBounds(20, 20, 100, 25);
        add(lblId);

        txtIdPeminjaman = new JTextField();
        txtIdPeminjaman.setBounds(130, 20, 80, 25);
        txtIdPeminjaman.setEnabled(false);
        add(txtIdPeminjaman);

        JLabel lblIdAnggota = new JLabel("ID Anggota");
        lblIdAnggota.setBounds(20, 55, 100, 25);
        add(lblIdAnggota);

        txtIdAnggota = new JTextField();
        txtIdAnggota.setBounds(130, 55, 80, 25);
        add(txtIdAnggota);

        btnCariAnggota = new JButton("Cari");
        btnCariAnggota.setBounds(220, 55, 65, 25);
        add(btnCariAnggota);

        lblNamaAnggota = new JLabel("Nama Anggota");
        lblNamaAnggota.setBounds(295, 55, 190, 25);
        add(lblNamaAnggota);

        JLabel lblIdBuku = new JLabel("ID Buku");
        lblIdBuku.setBounds(20, 90, 100, 25);
        add(lblIdBuku);

        txtIdBuku = new JTextField();
        txtIdBuku.setBounds(130, 90, 80, 25);
        add(txtIdBuku);

        btnCariBuku = new JButton("Cari");
        btnCariBuku.setBounds(220, 90, 65, 25);
        add(btnCariBuku);

        lblJudulBuku = new JLabel("Judul Buku");
        lblJudulBuku.setBounds(295, 90, 190, 25);
        add(lblJudulBuku);

        JLabel lblTglPinjam = new JLabel("Tanggal Pinjam");
        lblTglPinjam.setBounds(20, 125, 100, 25);
        add(lblTglPinjam);

        txtTanggalPinjam = new JTextField();
        txtTanggalPinjam.setBounds(130, 125, 155, 25);
        add(txtTanggalPinjam);

        JLabel lblFormatPinjam = new JLabel("Format: YYYY/MM/DD");
        lblFormatPinjam.setBounds(295, 125, 180, 25);
        add(lblFormatPinjam);

        JLabel lblTglKembali = new JLabel("Tanggal Kembali");
        lblTglKembali.setBounds(20, 160, 100, 25);
        add(lblTglKembali);

        txtTanggalKembali = new JTextField();
        txtTanggalKembali.setBounds(130, 160, 155, 25);
        add(txtTanggalKembali);

        JLabel lblFormatKembali = new JLabel("Format: YYYY/MM/DD");
        lblFormatKembali.setBounds(295, 160, 180, 25);
        add(lblFormatKembali);

        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(20, 200, 85, 25);
        add(btnSimpan);

        btnTambahBaru = new JButton("Tambah Baru");
        btnTambahBaru.setBounds(20, 235, 115, 25);
        add(btnTambahBaru);

        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(140, 235, 75, 25);
        add(btnHapus);

        tblPeminjaman = new JTable();
        JScrollPane scrollPane = new JScrollPane(tblPeminjaman);
        scrollPane.setBounds(20, 270, 470, 140);
        add(scrollPane);

        // Cari Anggota berdasarkan ID
        btnCariAnggota.addActionListener(evt -> {
            if (!txtIdAnggota.getText().trim().isEmpty()) {
                int id = Integer.parseInt(txtIdAnggota.getText().trim());
                Anggota ang = new Anggota().getById(id);
                if (ang.getIdanggota() != 0) {
                    lblNamaAnggota.setText(ang.getNama());
                } else {
                    lblNamaAnggota.setText("Anggota tidak ditemukan!");
                }
            }
        });

        // Cari Buku berdasarkan ID
        btnCariBuku.addActionListener(evt -> {
            if (!txtIdBuku.getText().trim().isEmpty()) {
                int id = Integer.parseInt(txtIdBuku.getText().trim());
                Buku buku = new Buku().getById(id);
                if (buku.getIdbuku() != 0) {
                    lblJudulBuku.setText(buku.getJudul());
                } else {
                    lblJudulBuku.setText("Buku tidak ditemukan!");
                }
            }
        });

        // Simpan / Update Peminjaman & Pengembalian
        btnSimpan.addActionListener(evt -> {
            Peminjaman pinjam = new Peminjaman();
            pinjam.setIdpeminjaman(Integer.parseInt(txtIdPeminjaman.getText()));
            pinjam.setAnggota(new Anggota().getById(Integer.parseInt(txtIdAnggota.getText().trim())));
            pinjam.setBuku(new Buku().getById(Integer.parseInt(txtIdBuku.getText().trim())));
            pinjam.setTanggalPinjam(txtTanggalPinjam.getText().trim());
            pinjam.setTanggalKembali(txtTanggalKembali.getText().trim());
            pinjam.save();
            txtIdPeminjaman.setText(Integer.toString(pinjam.getIdpeminjaman()));
            tampilkanData();
        });

        // Hapus Peminjaman
        btnHapus.addActionListener(evt -> {
            DefaultTableModel model = (DefaultTableModel) tblPeminjaman.getModel();
            int row = tblPeminjaman.getSelectedRow();
            if (row != -1) {
                Peminjaman pinjam = new Peminjaman().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
                pinjam.delete();
                kosongkanForm();
                tampilkanData();
            }
        });

        btnTambahBaru.addActionListener(evt -> kosongkanForm());

        // Klik baris tabel untuk pengembalian / edit data
        tblPeminjaman.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                DefaultTableModel model = (DefaultTableModel) tblPeminjaman.getModel();
                int row = tblPeminjaman.getSelectedRow();
                Peminjaman pinjam = new Peminjaman().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));

                txtIdPeminjaman.setText(String.valueOf(pinjam.getIdpeminjaman()));
                txtIdAnggota.setText(String.valueOf(pinjam.getAnggota().getIdanggota()));
                lblNamaAnggota.setText(pinjam.getAnggota().getNama());
                txtIdBuku.setText(String.valueOf(pinjam.getBuku().getIdbuku()));
                lblJudulBuku.setText(pinjam.getBuku().getJudul());
                txtTanggalPinjam.setText(pinjam.getTanggalPinjam());
                txtTanggalKembali.setText(pinjam.getTanggalKembali() != null ? pinjam.getTanggalKembali() : "");
            }
        });
    }

    public void kosongkanForm() {
        txtIdPeminjaman.setText("0");
        txtIdAnggota.setText("");
        lblNamaAnggota.setText("Nama Anggota");
        txtIdBuku.setText("");
        lblJudulBuku.setText("Judul Buku");
        txtTanggalPinjam.setText("");
        txtTanggalKembali.setText("");
    }

    public void tampilkanData() {
        String[] kolom = {"ID", "Nama Anggota", "Judul Buku", "Tanggal Pinjam", "Tanggal Kembali"};
        ArrayList<Peminjaman> list = new Peminjaman().getAll();
        Object[] rowData = new Object[5];

        tblPeminjaman.setModel(new DefaultTableModel(new Object[][]{}, kolom));

        for (Peminjaman pinjam : list) {
            rowData[0] = pinjam.getIdpeminjaman();
            rowData[1] = pinjam.getAnggota().getNama();
            rowData[2] = pinjam.getBuku().getJudul();
            rowData[3] = pinjam.getTanggalPinjam();
            rowData[4] = pinjam.getTanggalKembali();
            ((DefaultTableModel) tblPeminjaman.getModel()).addRow(rowData);
        }
    }

    public static void main(String[] args) {
        new FrmPeminjaman().setVisible(true);
    }
}