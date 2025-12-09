package dao;
import model.Transaksi;
import java.util.List;

public interface TransaksiDAO {
    List<Transaksi> getAll();
    void add(int pid, int bid, int jml, double total, String tgl);
    void delete(int id);
}