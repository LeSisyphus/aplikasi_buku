package model;

public class Barang {
    private int id;
    private String namaBarang;
    private double hargaSatuan;
    private int stok;

    public Barang(int id, String namaBarang, double hargaSatuan, int stok) {
        this.id = id;
        this.namaBarang = namaBarang;
        this.hargaSatuan = hargaSatuan;
        this.stok = stok;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }

    public double getHargaSatuan() { return hargaSatuan; }
    public void setHargaSatuan(double hargaSatuan) { this.hargaSatuan = hargaSatuan; }

    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }
}