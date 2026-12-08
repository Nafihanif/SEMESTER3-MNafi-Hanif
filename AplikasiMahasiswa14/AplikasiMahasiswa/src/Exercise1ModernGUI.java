import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;

public class Exercise1ModernGUI {
    // Palet Warna Modern (Slate, Emerald, Blue, Rose)
    private static final Color BG_MAIN = new Color(241, 245, 249);
    private static final Color BG_CARD = Color.WHITE;
    private static final Color HEADER_DARK = new Color(15, 23, 42);
    private static final Color TEXT_PRIMARY = new Color(30, 41, 59);
    private static final Color TEXT_MUTED = new Color(100, 116, 139);
    private static final Color BORDER_COLOR = new Color(203, 213, 225);

    private static final Color COLOR_CREATE = new Color(16, 185, 129);
    private static final Color COLOR_UPDATE = new Color(37, 99, 235);
    private static final Color COLOR_DELETE = new Color(225, 29, 72);
    private static final Color COLOR_NEUTRAL = new Color(71, 85, 105);

    // Tipografi
    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.PLAIN, 12);
    private static final Font FONT_SECTION = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font FONT_INPUT = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 12);

    // Komponen UI
    private static JFrame frame;
    private static JTextField txtNIM, txtNama, txtSearch;
    private static JComboBox<String> cmbProdi;
    private static JButton btnCreate, btnUpdate, btnDelete, btnReset, btnEdit, btnView;
    private static DefaultTableModel model;
    private static JTable tabel;
    private static TableRowSorter<DefaultTableModel> sorter;
    private static JLabel lblTotalData;
    private static int selectedModelRow = -1;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Exercise1ModernGUI::createAndShowGUI);
    }

    private static void createAndShowGUI() {
        frame = new JFrame("Sistem Manajemen Data Mahasiswa — Exercise 1");
        frame.setSize(860, 520);
        frame.setMinimumSize(new Dimension(760, 460));
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // 1. HEADER BANNER (NORTH)
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(HEADER_DARK);
        headerPanel.setBorder(new EmptyBorder(16, 24, 16, 24));

        JLabel lblTitle = new JLabel("MANAJEMEN DATA MAHASISWA");
        lblTitle.setFont(FONT_TITLE);
        lblTitle.setForeground(Color.WHITE);

        JLabel lblSubtitle = new JLabel("Desktop CRUD Interface • Pemrograman Berorientasi Objek");
        lblSubtitle.setFont(FONT_SUBTITLE);
        lblSubtitle.setForeground(new Color(148, 163, 184));

        JPanel titleBox = new JPanel(new GridLayout(2, 1, 0, 2));
        titleBox.setOpaque(false);
        titleBox.add(lblTitle);
        titleBox.add(lblSubtitle);
        headerPanel.add(titleBox, BorderLayout.WEST);

        frame.add(headerPanel, BorderLayout.NORTH);

        // 2. KONTEN UTAMA (CENTER)
        JPanel contentWrapper = new JPanel(new BorderLayout(16, 16));
        contentWrapper.setBackground(BG_MAIN);
        contentWrapper.setBorder(new EmptyBorder(18, 20, 18, 20));

        contentWrapper.add(buildFormCard(), BorderLayout.WEST);
        contentWrapper.add(buildTableCard(), BorderLayout.CENTER);

        frame.add(contentWrapper, BorderLayout.CENTER);

        // Muat contoh data awal agar tampilan tabel langsung terlihat
        seedInitialData();
        registerEvents();

        frame.setVisible(true);
    }

    // Panel Kiri: Kartu Formulir Input & Tombol CRUD
    private static JPanel buildFormCard() {
        JPanel card = new JPanel(new BorderLayout(0, 14));
        card.setBackground(BG_CARD);
        card.setPreferredSize(new Dimension(310, 0));
        card.setBorder(new CompoundBorder(
            new LineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(16, 18, 16, 18)
        ));

        JLabel lblFormHeader = new JLabel("Form Data Mahasiswa");
        lblFormHeader.setFont(FONT_SECTION);
        lblFormHeader.setForeground(TEXT_PRIMARY);
        lblFormHeader.setBorder(new MatteBorder(0, 0, 1, 0, BORDER_COLOR));
        card.add(lblFormHeader, BorderLayout.NORTH);

        // GridBagLayout untuk menyusun label & field input dengan rapi
        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        // Input NIM
        gbc.gridy = 0;
        gbc.insets = new Insets(4, 0, 4, 0);
        fieldsPanel.add(createFieldLabel("NIM (Nomor Induk Mahasiswa)"), gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 12, 0);
        txtNIM = createStyledTextField();
        fieldsPanel.add(txtNIM, gbc);

        // Input Nama
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 4, 0);
        fieldsPanel.add(createFieldLabel("Nama Lengkap"), gbc);

        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 12, 0);
        txtNama = createStyledTextField();
        fieldsPanel.add(txtNama, gbc);

        // Input Program Studi (JComboBox)
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 4, 0);
        fieldsPanel.add(createFieldLabel("Program Studi"), gbc);

        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 12, 0);
        String[] prodiList = {
            "D4 Teknik Informatika",
            "D4 Sistem Informasi Bisnis",
            "D2 Pengembangan Piranti Lunak"
        };
        cmbProdi = new JComboBox<>(prodiList);
        cmbProdi.setFont(FONT_INPUT);
        cmbProdi.setBackground(Color.WHITE);
        cmbProdi.setPreferredSize(new Dimension(0, 34));
        fieldsPanel.add(cmbProdi, gbc);

        // Spacer agar elemen terdorong ke atas
        gbc.gridy = 6;
        gbc.weighty = 1.0;
        fieldsPanel.add(Box.createVerticalGlue(), gbc);

        card.add(fieldsPanel, BorderLayout.CENTER);

        // Grid 2x2 untuk tombol CRUD
        JPanel buttonGrid = new JPanel(new GridLayout(2, 2, 8, 8));
        buttonGrid.setOpaque(false);

        btnCreate = createStyledButton("Create", COLOR_CREATE, Color.WHITE);
        btnUpdate = createStyledButton("Update", COLOR_UPDATE, Color.WHITE);
        btnDelete = createStyledButton("Delete", COLOR_DELETE, Color.WHITE);
        btnReset = createStyledButton("Reset", COLOR_NEUTRAL, Color.WHITE);

        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        buttonGrid.add(btnCreate);
        buttonGrid.add(btnUpdate);
        buttonGrid.add(btnDelete);
        buttonGrid.add(btnReset);

        card.add(buttonGrid, BorderLayout.SOUTH);
        return card;
    }

    // Panel Kanan: Kartu Tabel Data, Pencarian, & Tombol Aksi
    private static JPanel buildTableCard() {
        JPanel card = new JPanel(new BorderLayout(0, 12));
        card.setBackground(BG_CARD);
        card.setBorder(new CompoundBorder(
            new LineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(16, 18, 16, 18)
        ));

        // Baris atas tabel: Judul + Kolom Pencarian
        JPanel topBar = new JPanel(new BorderLayout(10, 0));
        topBar.setOpaque(false);

        JLabel lblTableHeader = new JLabel("Daftar Mahasiswa");
        lblTableHeader.setFont(FONT_SECTION);
        lblTableHeader.setForeground(TEXT_PRIMARY);
        topBar.add(lblTableHeader, BorderLayout.WEST);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        searchPanel.setOpaque(false);
        JLabel lblCari = new JLabel("Cari:");
        lblCari.setFont(FONT_LABEL);
        lblCari.setForeground(TEXT_MUTED);

        txtSearch = createStyledTextField();
        txtSearch.setPreferredSize(new Dimension(180, 30));
        searchPanel.add(lblCari);
        searchPanel.add(txtSearch);
        topBar.add(searchPanel, BorderLayout.EAST);

        card.add(topBar, BorderLayout.NORTH);

        // Setup JTable (Read-Only)
        String[] kolom = {"NIM", "Nama Mahasiswa", "Program Studi"};
        model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);
        tabel.setFont(FONT_INPUT);
        tabel.setRowHeight(30);
        tabel.setShowVerticalLines(false);
        tabel.setGridColor(new Color(226, 232, 240));
        tabel.setSelectionBackground(new Color(219, 234, 254));
        tabel.setSelectionForeground(TEXT_PRIMARY);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Styling Header Tabel
        JTableHeader header = tabel.getTableHeader();
        header.setFont(FONT_LABEL);
        header.setBackground(new Color(248, 250, 252));
        header.setForeground(TEXT_PRIMARY);
        header.setPreferredSize(new Dimension(0, 34));

        // Pengaturan lebar kolom proporsional
        tabel.getColumnModel().getColumn(0).setPreferredWidth(100);
        tabel.getColumnModel().getColumn(1).setPreferredWidth(170);
        tabel.getColumnModel().getColumn(2).setPreferredWidth(180);

        sorter = new TableRowSorter<>(model);
        tabel.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(tabel);
        scrollPane.setBorder(new LineBorder(BORDER_COLOR, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        card.add(scrollPane, BorderLayout.CENTER);

        // Baris bawah tabel: Info jumlah data + Tombol Edit & View
        JPanel bottomBar = new JPanel(new BorderLayout());
        bottomBar.setOpaque(false);

        lblTotalData = new JLabel("Total: 0 data");
        lblTotalData.setFont(FONT_SUBTITLE);
        lblTotalData.setForeground(TEXT_MUTED);
        bottomBar.add(lblTotalData, BorderLayout.WEST);

        JPanel actionButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actionButtons.setOpaque(false);

        btnEdit = createStyledButton("Edit Terpilih", new Color(245, 158, 11), Color.WHITE);
        btnView = createStyledButton("View Detail", new Color(14, 165, 233), Color.WHITE);

        actionButtons.add(btnEdit);
        actionButtons.add(btnView);
        bottomBar.add(actionButtons, BorderLayout.EAST);

        card.add(bottomBar, BorderLayout.SOUTH);
        return card;
    }

    // ==================== EVENT HANDLER CRUD ====================
    private static void registerEvents() {
        // CREATE
        btnCreate.addActionListener(e -> {
            String nim = txtNIM.getText().trim();
            String nama = txtNama.getText().trim();
            String prodi = cmbProdi.getSelectedItem().toString();

            if (!validasiInput(nim, nama)) return;

            // Cek duplikasi NIM di tabel
            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 0).toString().equals(nim)) {
                    JOptionPane.showMessageDialog(frame, "NIM " + nim + " sudah terdaftar!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            }

            model.addRow(new Object[]{nim, nama, prodi});
            updateRowCounter();
            resetForm();
            JOptionPane.showMessageDialog(frame, "Data berhasil ditambahkan ke tabel!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        });

        // EDIT (Muat baris terpilih ke form)
        btnEdit.addActionListener(e -> {
            int viewRow = tabel.getSelectedRow();
            if (viewRow == -1) {
                JOptionPane.showMessageDialog(frame, "Pilih baris pada tabel terlebih dahulu!", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            selectedModelRow = tabel.convertRowIndexToModel(viewRow);
            txtNIM.setText(model.getValueAt(selectedModelRow, 0).toString());
            txtNama.setText(model.getValueAt(selectedModelRow, 1).toString());
            cmbProdi.setSelectedItem(model.getValueAt(selectedModelRow, 2).toString());

            txtNIM.setEditable(false);
            txtNIM.setBackground(new Color(241, 245, 249));
            btnCreate.setEnabled(false);
            btnUpdate.setEnabled(true);
            btnDelete.setEnabled(true);
        });

        // UPDATE
        btnUpdate.addActionListener(e -> {
            if (selectedModelRow == -1) return;
            String nim = txtNIM.getText().trim();
            String nama = txtNama.getText().trim();
            String prodi = cmbProdi.getSelectedItem().toString();

            if (!validasiInput(nim, nama)) return;

            model.setValueAt(nama, selectedModelRow, 1);
            model.setValueAt(prodi, selectedModelRow, 2);

            resetForm();
            JOptionPane.showMessageDialog(frame, "Data berhasil diperbarui!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        });

        // DELETE
        btnDelete.addActionListener(e -> {
            if (selectedModelRow == -1) return;
            String nim = model.getValueAt(selectedModelRow, 0).toString();
            int confirm = JOptionPane.showConfirmDialog(
                frame,
                "Yakin ingin menghapus data NIM " + nim + "?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                model.removeRow(selectedModelRow);
                updateRowCounter();
                resetForm();
            }
        });

        // VIEW DETAIL
        btnView.addActionListener(e -> {
            int viewRow = tabel.getSelectedRow();
            if (viewRow == -1) {
                JOptionPane.showMessageDialog(frame, "Pilih baris pada tabel terlebih dahulu!", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            int modelRow = tabel.convertRowIndexToModel(viewRow);
            String detail = "NIM           : " + model.getValueAt(modelRow, 0)
                          + "\nNama          : " + model.getValueAt(modelRow, 1)
                          + "\nProgram Studi : " + model.getValueAt(modelRow, 2);

            JOptionPane.showMessageDialog(frame, detail, "Detail Data Mahasiswa", JOptionPane.INFORMATION_MESSAGE);
        });

        // RESET
        btnReset.addActionListener(e -> resetForm());

        // LIVE SEARCH FILTER
        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { filterTable(); }
            @Override
            public void removeUpdate(DocumentEvent e) { filterTable(); }
            @Override
            public void changedUpdate(DocumentEvent e) { filterTable(); }
        });
    }

    // ==================== HELPER METHODS ====================
    private static void filterTable() {
        String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + keyword));
        }
    }

    private static boolean validasiInput(String nim, String nama) {
        if (nim.isEmpty() || nama.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "NIM dan Nama wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            Long.parseLong(nim);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "NIM harus berupa angka!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private static void resetForm() {
        txtNIM.setText("");
        txtNama.setText("");
        cmbProdi.setSelectedIndex(0);
        txtNIM.setEditable(true);
        txtNIM.setBackground(Color.WHITE);

        selectedModelRow = -1;
        btnCreate.setEnabled(true);
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);
        tabel.clearSelection();
    }

    private static void seedInitialData() {
        model.addRow(new Object[]{"2441720001", "Siti Aminah", "D4 Teknik Informatika"});
        model.addRow(new Object[]{"2441720042", "Budi Santoso", "D4 Sistem Informasi Bisnis"});
        model.addRow(new Object[]{"2441720108", "Rina Kartika", "D4 Teknik Informatika"});
        updateRowCounter();
    }

    private static void updateRowCounter() {
        lblTotalData.setText("Total: " + model.getRowCount() + " data");
    }

    private static JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_LABEL);
        label.setForeground(TEXT_PRIMARY);
        return label;
    }

    private static JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setFont(FONT_INPUT);
        field.setPreferredSize(new Dimension(0, 34));
        field.setBorder(new CompoundBorder(
            new LineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(4, 10, 4, 10)
        ));
        return field;
    }

    private static JButton createStyledButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9, 14, 9, 14));
        return btn;
    }
}