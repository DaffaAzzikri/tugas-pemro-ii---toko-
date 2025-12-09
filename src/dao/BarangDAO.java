package dao;
import model.Barang;
import java.util.List;

public interface BarangDAO {
    List<Barang> getAll();
    void add(Barang b);
    void update(Barang b);
    void delete(int id);
}