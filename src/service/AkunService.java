package service;

import dao.AkunDAO;
import dao.impl.AkunDAOImpl;
import model.Akun;
import java.util.List;

public class AkunService {
    private AkunDAO dao = new AkunDAOImpl();

    public boolean login(String username, String password) {
        return dao.validasiLogin(username, password);
    }

    public List<Akun> getAll() {
        return dao.getAll();
    }

    public void addAkun(String username, String password) {
        dao.add(new Akun(0, username, password));
    }

    public void updateAkun(int id, String username, String password) {
        dao.update(new Akun(id, username, password));
    }

    public void deleteAkun(int id) {
        dao.delete(id);
    }
}