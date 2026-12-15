package my_project.control;

import KAGO_framework.model.abitur.netz.Client;

public class ChatClient extends Client{

    public ChatClient(String pServerIP,int pServerPort) {
        super(pServerIP, pServerPort);
    }

    @Override
    public void processMessage(String pMessage) {
        String[] teile = pMessage.split(":", 3);
        String befehl = teile[0];

    }

    public void anmelden(String name){
        send("LOGIN:"+ name);
    }
    public void abmelden(){
        if(isConnected()){
            send("QUIT");
            close();
        }
    }
    public void wechselRaum(String raum){
        send("JOIN:" + raum);
    }
    public void sendeNachricht(String nachricht, String empfaenger){
        if(nachricht == null || nachricht.trim().isEmpty()){
            return;
        }
        if(empfaenger.equals("allgemein")){
            send("MSG:"+nachricht);
        }else{
            send("WHISPER:"+ empfaenger + nachricht);
        }

    }
    private String uebersetzeFehler(String pCode) {
        switch (pCode) {
            case "NAME_TAKEN":
                return "Dieser Benutzername ist bereits vergeben!";
            case "EMPTY_NAME":
                return "Bitte gib einen Benutzernamen ein!";
            case "USER_NOT_FOUND":
                return "Der Empfänger wurde nicht gefunden!";
            case "NOT_LOGGED_IN":
                return "Du bist nicht angemeldet!";
            default:
                return "Unbekannter Fehler: " + pCode;
        }
    }
}
