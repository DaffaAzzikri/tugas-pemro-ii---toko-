package dao;
import model.Akun;
import java.util.List;

public interface AkunDAO {
    List<Akun> getAll();
    void add(Akun a);
    void update(Akun a);
    void delete(int id);
    boolean validasiLogin(String username, String password);
}