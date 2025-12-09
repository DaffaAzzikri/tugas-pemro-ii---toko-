package service;

import dao.TransaksiDAO;
import dao.impl.TransaksiDAOImpl;
import model.Transaksi;
import java.util.List;

public class TransaksiService {
    
    private TransaksiDAO dao = new TransaksiDAOImpl();

    public List<Transaksi> getAll() {
        return dao.getAll();
    }

    public void addTransaksi(int pid, int bid, int jml, double hargaBarang, String tgl) {
        double total = jml * hargaBarang;
        dao.add(pid, bid, jml, total, tgl);
    }
    
    public void deleteTransaksi(int id) {
        dao.delete(id);
    }
}