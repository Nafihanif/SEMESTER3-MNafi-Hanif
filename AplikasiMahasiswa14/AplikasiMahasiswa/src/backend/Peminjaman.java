package backend;

import java.util.ArrayList;
import java.sql.*;

public class Peminjaman {
    private int idpeminjaman;
    private Anggota anggota = new Anggota();
    private Buku buku = new Buku();
    private String tanggalPinjam;
    private String tanggalKembali;

    public int getIdpeminjaman() {
        return idpeminjaman;
    }

    public void setIdpeminjaman(int idpeminjaman) {
        this.idpeminjaman = idpeminjaman;
    }

    public Anggota getAnggota() {
        return anggota;
    }

    public void setAnggota(Anggota anggota) {
        this.anggota = anggota;
    }

    public Buku getBuku() {
        return buku;
    }

    public void setBuku(Buku buku) {
        this.buku = buku;
    }

    public String getTanggalPinjam() {
        return tanggalPinjam;
    }

    public void setTanggalPinjam(String tanggalPinjam) {
        this.tanggalPinjam = tanggalPinjam;
    }

    public String getTanggalKembali() {
        return tanggalKembali;
    }

    public void setTanggalKembali(String tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }

    public Peminjaman() {
    }

    public Peminjaman(Anggota anggota, Buku buku, String tanggalPinjam, String tanggalKembali) {
        this.anggota = anggota;
        this.buku = buku;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalKembali = tanggalKembali;
    }

    public Peminjaman getById(int id) {
        Peminjaman pinjam = new Peminjaman();
        ResultSet rs = DBHelper.selectQuery("SELECT "
                + "p.idpeminjaman AS idpeminjaman, "
                + "p.tanggalpinjam AS tanggalpinjam, "
                + "p.tanggalkembali AS tanggalkembali, "
                + "a.idanggota AS idanggota, "
                + "a.nama AS nama_anggota, "
                + "a.alamat AS alamat, "
                + "a.telepon AS telepon, "
                + "b.idbuku AS idbuku, "
                + "b.judul AS judul, "
                + "b.penerbit AS penerbit, "
                + "b.penulis AS penulis "
                + "FROM peminjaman p "
                + "LEFT JOIN anggota a ON p.idanggota = a.idanggota "
                + "LEFT JOIN buku b ON p.idbuku = b.idbuku "
                + "WHERE p.idpeminjaman = '" + id + "'");
        try {
            while (rs.next()) {
                pinjam = new Peminjaman();
                pinjam.setIdpeminjaman(rs.getInt("idpeminjaman"));
                pinjam.getAnggota().setIdanggota(rs.getInt("idanggota"));
                pinjam.getAnggota().setNama(rs.getString("nama_anggota"));
                pinjam.getAnggota().setAlamat(rs.getString("alamat"));
                pinjam.getAnggota().setTelepon(rs.getString("telepon"));
                pinjam.getBuku().setIdbuku(rs.getInt("idbuku"));
                pinjam.getBuku().setJudul(rs.getString("judul"));
                pinjam.getBuku().setPenerbit(rs.getString("penerbit"));
                pinjam.getBuku().setPenulis(rs.getString("penulis"));
                pinjam.setTanggalPinjam(rs.getString("tanggalpinjam"));
                pinjam.setTanggalKembali(rs.getString("tanggalkembali"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return pinjam;
    }

    public ArrayList<Peminjaman> getAll() {
        ArrayList<Peminjaman> ListPeminjaman = new ArrayList<>();
        ResultSet rs = DBHelper.selectQuery("SELECT "
                + "p.idpeminjaman AS idpeminjaman, "
                + "p.tanggalpinjam AS tanggalpinjam, "
                + "p.tanggalkembali AS tanggalkembali, "
                + "a.idanggota AS idanggota, "
                + "a.nama AS nama_anggota, "
                + "a.alamat AS alamat, "
                + "a.telepon AS telepon, "
                + "b.idbuku AS idbuku, "
                + "b.judul AS judul, "
                + "b.penerbit AS penerbit, "
                + "b.penulis AS penulis "
                + "FROM peminjaman p "
                + "LEFT JOIN anggota a ON p.idanggota = a.idanggota "
                + "LEFT JOIN buku b ON p.idbuku = b.idbuku");
        try {
            while (rs.next()) {
                Peminjaman pinjam = new Peminjaman();
                pinjam.setIdpeminjaman(rs.getInt("idpeminjaman"));
                pinjam.getAnggota().setIdanggota(rs.getInt("idanggota"));
                pinjam.getAnggota().setNama(rs.getString("nama_anggota"));
                pinjam.getAnggota().setAlamat(rs.getString("alamat"));
                pinjam.getAnggota().setTelepon(rs.getString("telepon"));
                pinjam.getBuku().setIdbuku(rs.getInt("idbuku"));
                pinjam.getBuku().setJudul(rs.getString("judul"));
                pinjam.getBuku().setPenerbit(rs.getString("penerbit"));
                pinjam.getBuku().setPenulis(rs.getString("penulis"));
                pinjam.setTanggalPinjam(rs.getString("tanggalpinjam"));
                pinjam.setTanggalKembali(rs.getString("tanggalkembali"));
                ListPeminjaman.add(pinjam);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ListPeminjaman;
    }

    public ArrayList<Peminjaman> search(String keyword) {
        ArrayList<Peminjaman> ListPeminjaman = new ArrayList<>();
        ResultSet rs = DBHelper.selectQuery("SELECT "
                + "p.idpeminjaman AS idpeminjaman, "
                + "p.tanggalpinjam AS tanggalpinjam, "
                + "p.tanggalkembali AS tanggalkembali, "
                + "a.idanggota AS idanggota, "
                + "a.nama AS nama_anggota, "
                + "a.alamat AS alamat, "
                + "a.telepon AS telepon, "
                + "b.idbuku AS idbuku, "
                + "b.judul AS judul, "
                + "b.penerbit AS penerbit, "
                + "b.penulis AS penulis "
                + "FROM peminjaman p "
                + "LEFT JOIN anggota a ON p.idanggota = a.idanggota "
                + "LEFT JOIN buku b ON p.idbuku = b.idbuku "
                + "WHERE a.nama LIKE '%" + keyword + "%' "
                + "OR b.judul LIKE '%" + keyword + "%'");
        try {
            while (rs.next()) {
                Peminjaman pinjam = new Peminjaman();
                pinjam.setIdpeminjaman(rs.getInt("idpeminjaman"));
                pinjam.getAnggota().setIdanggota(rs.getInt("idanggota"));
                pinjam.getAnggota().setNama(rs.getString("nama_anggota"));
                pinjam.getAnggota().setAlamat(rs.getString("alamat"));
                pinjam.getAnggota().setTelepon(rs.getString("telepon"));
                pinjam.getBuku().setIdbuku(rs.getInt("idbuku"));
                pinjam.getBuku().setJudul(rs.getString("judul"));
                pinjam.getBuku().setPenerbit(rs.getString("penerbit"));
                pinjam.getBuku().setPenulis(rs.getString("penulis"));
                pinjam.setTanggalPinjam(rs.getString("tanggalpinjam"));
                pinjam.setTanggalKembali(rs.getString("tanggalkembali"));
                ListPeminjaman.add(pinjam);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ListPeminjaman;
    }

    public void save() {
        String tglKembaliSql = (this.tanggalKembali == null || this.tanggalKembali.trim().isEmpty())
                ? "NULL"
                : "'" + this.tanggalKembali + "'";

        if (getById(idpeminjaman).getIdpeminjaman() == 0) {
            String SQL = "INSERT INTO peminjaman (idanggota, idbuku, tanggalpinjam, tanggalkembali) VALUES('"
                    + this.getAnggota().getIdanggota() + "', '"
                    + this.getBuku().getIdbuku() + "', '"
                    + this.tanggalPinjam + "', "
                    + tglKembaliSql + ")";
            this.idpeminjaman = DBHelper.insertQueryGetId(SQL);
        } else {
            String SQL = "UPDATE peminjaman SET "
                    + "idanggota = '" + this.getAnggota().getIdanggota() + "', "
                    + "idbuku = '" + this.getBuku().getIdbuku() + "', "
                    + "tanggalpinjam = '" + this.tanggalPinjam + "', "
                    + "tanggalkembali = " + tglKembaliSql + " "
                    + "WHERE idpeminjaman = '" + this.idpeminjaman + "'";
            DBHelper.executeQuery(SQL);
        }
    }

    public void delete() {
        String SQL = "DELETE FROM peminjaman WHERE idpeminjaman = '" + this.idpeminjaman + "'";
        DBHelper.executeQuery(SQL);
    }
}