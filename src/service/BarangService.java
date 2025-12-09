package service;

import dao.BarangDAO;
import dao.impl.BarangDAOImpl;
import model.Barang;
import java.util.List;

public class BarangService {
    
    private BarangDAO dao = new BarangDAOImpl();

    public List<Barang> getAll() {
        return dao.getAll();
    }

    public void addBarang(String nama, String merk, double harga, int stok) {
        dao.add(new Barang(0, nama, merk, harga, stok));
    }

    public void updateBarang(int id, String nama, String merk, double harga, int stok) {
        dao.update(new Barang(id, nama, merk, harga, stok));
    }

    public void deleteBarang(int id) {
        dao.delete(id);
    }
}