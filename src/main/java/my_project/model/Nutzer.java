package my_project.model;

public class Nutzer {

    private String ip;
    private int port;
    private String username;
    private String password;
    private String raum;

    public Nutzer(String ip, int port, String username, String password) {
        this.ip = ip;
        this.port = port;
        this.username = username;
        this.password = password;
    }

    public String getIp(){
        return this.ip;
    }
    public int getPort(){
        return this.port;
    }
    public String getUsername(){
        return this.username;
    }
    public String getRaum(){
        return this.raum;
    }
}
