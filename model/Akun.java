package model;

public class Akun {
    private int id;
    private String username;
    private String nama;
    private String email;

    public Akun(int id, String username, String nama, String email) {
        this.id = id;
        this.username = username;
        this.nama = nama;
        this.email = email;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}