package model;

public class Transaksi {
    private int id;
    private String tanggal;
    private int pelangganId;
    private String namaPelanggan;
    private double totalBayar;

    public Transaksi(int id, String tanggal, int pelangganId, String namaPelanggan, double totalBayar) {
        this.id = id;
        this.tanggal = tanggal;
        this.pelangganId = pelangganId;
        this.namaPelanggan = namaPelanggan;
        this.totalBayar = totalBayar;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }

    public int getPelangganId() { return pelangganId; }
    public void setPelangganId(int pelangganId) { this.pelangganId = pelangganId; }
    
    public String getNamaPelanggan() { return namaPelanggan; }
    public void setNamaPelanggan(String namaPelanggan) { this.namaPelanggan = namaPelanggan; }

    public double getTotalBayar() { return totalBayar; }
    public void setTotalBayar(double totalBayar) { this.totalBayar = totalBayar; }
}