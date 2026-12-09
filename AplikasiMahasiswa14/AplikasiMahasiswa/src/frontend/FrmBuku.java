package frontend;

import backend.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmBuku extends JFrame {
    private JTextField txtIdBuku;
    private JComboBox<Object> cmbKategori;
    private JTextField txtJudul;
    private JTextField txtPenerbit;
    private JTextField txtPenulis;
    private JButton btnSimpan;
    private JButton btnTambahBaru;
    private JButton btnHapus;
    private JTextField txtCari;
    private JButton btnCari;
    private JTable tblBuku;

    public FrmBuku() {
        initComponents();
        tampilkanData();
        tampilkanCmbKategori();
        kosongkanForm();
    }

    private void initComponents() {
        setTitle("Form Buku");
        setSize(490, 465);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblId = new JLabel("ID Buku");
        lblId.setBounds(20, 20, 100, 25);
        add(lblId);

        txtIdBuku = new JTextField();
        txtIdBuku.setBounds(130, 20, 80, 25);
        txtIdBuku.setEnabled(false);
        add(txtIdBuku);

        JLabel lblKategori = new JLabel("Kategori");
        lblKategori.setBounds(20, 55, 100, 25);
        add(lblKategori);

        cmbKategori = new JComboBox<>();
        cmbKategori.setBounds(130, 55, 180, 25);
        add(cmbKategori);

        JLabel lblJudul = new JLabel("Judul");
        lblJudul.setBounds(20, 90, 100, 25);
        add(lblJudul);

        txtJudul = new JTextField();
        txtJudul.setBounds(130, 90, 330, 25);
        add(txtJudul);

        JLabel lblPenerbit = new JLabel("Penerbit");
        lblPenerbit.setBounds(20, 125, 100, 25);
        add(lblPenerbit);

        txtPenerbit = new JTextField();
        txtPenerbit.setBounds(130, 125, 180, 25);
        add(txtPenerbit);

        JLabel lblPenulis = new JLabel("Penulis");
        lblPenulis.setBounds(20, 160, 100, 25);
        add(lblPenulis);

        txtPenulis = new JTextField();
        txtPenulis.setBounds(130, 160, 180, 25);
        add(txtPenulis);

        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(20, 200, 85, 25);
        add(btnSimpan);

        btnTambahBaru = new JButton("Tambah Baru");
        btnTambahBaru.setBounds(20, 235, 115, 25);
        add(btnTambahBaru);

        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(140, 235, 75, 25);
        add(btnHapus);

        txtCari = new JTextField();
        txtCari.setBounds(220, 235, 170, 25);
        add(txtCari);

        btnCari = new JButton("Cari");
        btnCari.setBounds(395, 235, 65, 25);
        add(btnCari);

        tblBuku = new JTable();
        JScrollPane scrollPane = new JScrollPane(tblBuku);
        scrollPane.setBounds(20, 270, 440, 140);
        add(scrollPane);

        // Event Listeners
        btnSimpan.addActionListener(evt -> {
            Buku buku = new Buku();
            buku.setIdbuku(Integer.parseInt(txtIdBuku.getText()));
            buku.setKategori((Kategori) cmbKategori.getSelectedItem());
            buku.setJudul(txtJudul.getText());
            buku.setPenulis(txtPenulis.getText());
            buku.setPenerbit(txtPenerbit.getText());
            buku.save();
            txtIdBuku.setText(Integer.toString(buku.getIdbuku()));
            tampilkanData();
        });

        btnHapus.addActionListener(evt -> {
            DefaultTableModel model = (DefaultTableModel) tblBuku.getModel();
            int row = tblBuku.getSelectedRow();
            if (row != -1) {
                Buku buku = new Buku().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
                buku.delete();
                kosongkanForm();
                tampilkanData();
            }
        });

        btnTambahBaru.addActionListener(evt -> kosongkanForm());

        btnCari.addActionListener(evt -> cari(txtCari.getText()));

        tblBuku.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                DefaultTableModel model = (DefaultTableModel) tblBuku.getModel();
                int row = tblBuku.getSelectedRow();
                Buku buku = new Buku().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));

                txtIdBuku.setText(String.valueOf(buku.getIdbuku()));
                // Pilih kategori yang cocok di JComboBox berdasarkan idkategori
                for (int i = 0; i < cmbKategori.getItemCount(); i++) {
                    Kategori k = (Kategori) cmbKategori.getItemAt(i);
                    if (k.getIdkategori() == buku.getKategori().getIdkategori()) {
                        cmbKategori.setSelectedIndex(i);
                        break;
                    }
                }
                txtJudul.setText(buku.getJudul());
                txtPenerbit.setText(buku.getPenerbit());
                txtPenulis.setText(buku.getPenulis());
            }
        });
    }

    public void kosongkanForm() {
        txtIdBuku.setText("0");
        if (cmbKategori.getItemCount() > 0) {
            cmbKategori.setSelectedIndex(0);
        }
        txtJudul.setText("");
        txtPenulis.setText("");
        txtPenerbit.setText("");
    }

    public void tampilkanData() {
        String[] kolom = {"ID", "Kategori", "Judul", "Penulis", "Penerbit"};
        ArrayList<Buku> list = new Buku().getAll();
        Object[] rowData = new Object[5];

        tblBuku.setModel(new DefaultTableModel(new Object[][]{}, kolom));

        for (int i = 0; i < list.size(); i++) {
            rowData[0] = list.get(i).getIdbuku();
            rowData[1] = list.get(i).getKategori().getNama();
            rowData[2] = list.get(i).getJudul();
            rowData[3] = list.get(i).getPenulis();
            rowData[4] = list.get(i).getPenerbit();
            ((DefaultTableModel) tblBuku.getModel()).addRow(rowData);
        }
    }

    public void cari(String keyword) {
        String[] kolom = {"ID", "Kategori", "Judul", "Penulis", "Penerbit"};
        ArrayList<Buku> list = new Buku().search(keyword);
        Object[] rowData = new Object[5];

        tblBuku.setModel(new DefaultTableModel(new Object[][]{}, kolom));

        for (Buku buku : list) {
            rowData[0] = buku.getIdbuku();
            rowData[1] = buku.getKategori().getNama();
            rowData[2] = buku.getJudul();
            rowData[3] = buku.getPenulis();
            rowData[4] = buku.getPenerbit();
            ((DefaultTableModel) tblBuku.getModel()).addRow(rowData);
        }
    }

    public void tampilkanCmbKategori() {
        cmbKategori.setModel(new DefaultComboBoxModel<>(new Kategori().getAll().toArray()));
    }

    public static void main(String[] args) {
        new FrmBuku().setVisible(true);
    }
}