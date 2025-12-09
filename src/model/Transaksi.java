package model;

public class Transaksi {
    private int id, jumlah;
    private double totalHarga;
    private String tanggal, namaPelanggan, namaBarang;
    
    public Transaksi(int id, int jumlah, double total, String tanggal, String np, String nb) {
        this.id = id;
        this.jumlah = jumlah;
        this.totalHarga = total;
        this.tanggal = tanggal;
        this.namaPelanggan = np;
        this.namaBarang = nb;
    }
    
    public int getId() { return id; }
    public int getJumlah() { return jumlah; }
    public double getTotalHarga() { return totalHarga; }
    public String getTanggal() { return tanggal; }
    public String getNamaPelanggan() { return namaPelanggan; }
    public String getNamaBarang() { return namaBarang; }
}