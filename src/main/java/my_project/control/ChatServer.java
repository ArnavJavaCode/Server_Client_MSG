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

    }

    @Override
    public void processMessage(String pClientIP, int pClientPort, String pMessage) {
        String[] teile = pMessage.split(":");
        String befehl = teile[0];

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

        Nutzer absender = findeNutzer(pClientIP, pClientPort);
        if(absender == null){
            send(pClientIP,pClientPort,"ERR:NOT_LOGGED_IN");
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
