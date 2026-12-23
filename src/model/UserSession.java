package model;

public class UserSession {

    private final String username;
    private final String namaLengkap;
    private final String role; 

    public UserSession(String u, String n, String r) {
        this.username = u;
        this.namaLengkap = n;
        this.role = r;
    }

    public String getUsername()    { return username; }
    public String getNamaLengkap() { return namaLengkap; }
    public String getRole()        { return role; }
}