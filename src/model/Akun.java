package model;

public class Akun {
    private int id;
    private String username, password;

    public Akun(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    
    @Override
    public String toString() { return username; }
}