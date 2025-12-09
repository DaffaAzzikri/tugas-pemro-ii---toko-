package model;

public class Barang {
    private int id;
    private String nama;
    private String merk;
    private double harga;
    private int stok;

    public Barang(int id, String nama, String merk, double harga, int stok) {
        this.id = id;
        this.nama = nama;
        this.merk = merk;
        this.harga = harga;
        this.stok = stok;
    }
    
    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getMerk() { return merk; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }

    @Override
    public String toString() { return nama; }
}