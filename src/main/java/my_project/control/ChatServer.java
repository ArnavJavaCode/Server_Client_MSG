package my_project.control;

import KAGO_framework.model.abitur.datenstrukturen.List;
import KAGO_framework.model.abitur.netz.Server;
import my_project.model.Nutzer;


public class ChatServer extends Server {

    private List<Nutzer> pNutzerListe;

    public ChatServer(int pServerPort) {
        super(pServerPort);
        pNutzerListe = new List<Nutzer>();
    }

    public List<Nutzer> getpNutzerListe() {
        return pNutzerListe;
    }

    @Override
    public void processNewConnection(String pClientIP, int pClientPort) {
        System.out.println("Neue Verbindung: " + pClientIP + ":" + pClientPort);
    }

    @Override
    public void processMessage(String pClientIP, int pClientPort, String pMessage) {
        String[] teile = pMessage.split(":");
        String befehl = teile[0];

        //LOGIN
        if(befehl.equals("LOGIN") && teile.length >= 2){
            String wunschName = teile[1].trim();

            if(wunschName.isEmpty()){
                send(pClientIP,pClientPort,"ERR:EMPTY_NAME");
            }else if(findeNutzer(wunschName) != null){
                send(pClientIP,pClientPort,"ERR:NAME_ALREADY_TAKEN");
            }else {
                pNutzerListe.append(new Nutzer(pClientIP, pClientPort, wunschName));
                send(pClientIP,pClientPort,"OK:LOGIN_SUCCESS");
                send(pClientIP,pClientPort,"ROOM_INFO:allgemein");
                sendeNutzerToAll();
            }
        }

        //Nutzer muss eingeloggt sein
        Nutzer absender = findeNutzer(pClientIP, pClientPort);
        if(absender == null){
            send(pClientIP,pClientPort,"ERR:NOT_LOGGED_IN");
        }

        //JOIN<Raum>
        if(befehl.equals("JOIN") && teile.length >= 2){
            String neuerRaum = teile[1].trim();
            absender.setRaum(neuerRaum);
            send(pClientIP, pClientPort, "ROOM_INFO:"+neuerRaum);
        }

        //MSG
        else if(befehl.equals("MSG") && teile.length >= 2){
            String text = teile[1];
            if(teile.length == 3){
                text = teile[1]+":"+teile[2];
            }
            String zielRaum = absender.getRaum();
            pNutzerListe.toFirst();
            while(pNutzerListe.hasAccess()){
                Nutzer empfaenger = pNutzerListe.getContent();
                if(empfaenger.getRaum().equals(zielRaum)){
                    send(empfaenger.getIp(), empfaenger.getPort(), "CHAT" +absender.getUsername() + ":" + text);
                }
            }
        }

        //WHISPER
        else if(befehl.equals("WHISPER") && teile.length == 2) {
            String empfaengerName = teile[1].trim();
            String text = teile[2];

            Nutzer empfaenger = findeNutzer(empfaengerName);
            if (empfaenger != null) {
                send(empfaenger.getIp(), empfaenger.getPort(), "PRIVAT:" + absender.getUsername() + ":" + text);
                send(pClientIP, pClientPort, "PRIVAT:An " + empfaenger.getUsername() + ":" + text);
            } else {
                send(pClientIP, pClientPort, "ERR:USER_NOT_FOUND");
            }
        }

        //QUIT
        else if(befehl.equals("QUIT")){
            closeConnection(pClientIP, pClientPort);
        }

        else{
            send(pClientIP, pClientPort, "ERR:UNKNOWN_COMMAND");
        }
    }

    public void sendeNutzerToAll(){
        String namen = "";
        pNutzerListe.toFirst();
        while(pNutzerListe.hasAccess()){
            if(!namen.isEmpty()){
                namen += ":";
            }
            namen += pNutzerListe.getContent().getUsername();
            pNutzerListe.next();
        }
        sendToAll("USERLIST:" + namen);
    }

    @Override
    public void processClosingConnection(String pClientIP, int pClientPort) {
        if(findeNutzer(pClientIP, pClientPort)!= null){
            pNutzerListe.remove();
            sendeNutzerToAll();
        }
        System.out.println("Verbindung getrennt: "+pClientIP+":"+pClientPort);
    }

    public Nutzer findeNutzer(String ip, int port) {
        if(!pNutzerListe.isEmpty()){
            pNutzerListe.toFirst();
            while(pNutzerListe.hasAccess()){
                Nutzer current = pNutzerListe.getContent();
                if(current.getIp().equals(ip) && current.getPort() == port){
                    return current;
                }else{
                    pNutzerListe.next();
                }
            }}

        return null;
    }
    public Nutzer findeNutzer(String username) {
        if(!pNutzerListe.isEmpty()) {
            pNutzerListe.toFirst();
            while (pNutzerListe.hasAccess()) {
                Nutzer current = pNutzerListe.getContent();
                if (current.getUsername().equals(username)) {
                    return current;
                } else {
                    pNutzerListe.next();
                }
            }
        }
        return null;
    }
}
